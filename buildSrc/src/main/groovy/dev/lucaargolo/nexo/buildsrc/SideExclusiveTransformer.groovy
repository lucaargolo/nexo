package dev.lucaargolo.nexo.buildsrc

import org.objectweb.asm.*
import org.objectweb.asm.tree.*

class SideExclusiveTransformer {

    static final String SIDE_EXCLUSIVE_DESC = 'Ldev/lucaargolo/nexo/api/util/SideExclusive;'
    static final String FABRIC_ENV_DESC = 'Lnet/fabricmc/api/Environment;'
    static final String FABRIC_ENV_TYPE_DESC = 'Lnet/fabricmc/api/EnvType;'
    static final String NEOFORGE_ONLY_IN_DESC = 'Lnet/neoforged/api/distmarker/OnlyIn;'
    static final String NEOFORGE_DIST_DESC = 'Lnet/neoforged/api/distmarker/Dist;'

    static void transform(File dir, String loader) {
        if (!dir.exists()) return
        boolean isFabric = loader == 'fabric'
        boolean isNeoForge = loader == 'neoforge'
        if (!isFabric && !isNeoForge) return

        // Pass 1: discover @SideExclusive on classes so nested/anonymous classes inherit it
        Map<String, String> classSides = [:]
        List<File> classFiles = []
        dir.eachFileRecurse { File f ->
            if (!f.name.endsWith('.class')) return
            classFiles << f
            ClassNode node = new ClassNode()
            new ClassReader(f.bytes).accept(node, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG)
            String side = extractSide(node.visibleAnnotations)
            if (side != null) {
                classSides[node.name] = side
            }
        }

        // Pass 2: translate @SideExclusive into loader-native annotations (including lambdas and nested classes)
        for (File f : classFiles) {
            ClassNode node = new ClassNode()
            new ClassReader(f.bytes).accept(node, 0)
            boolean modified = false

            String classSide = extractSide(node.visibleAnnotations)
            if (classSide == null) {
                // Inherit from enclosing outer class if present
                String prefix = node.name
                int dollar = prefix.lastIndexOf('$')
                while (dollar > 0 && classSide == null) {
                    prefix = prefix.substring(0, dollar)
                    classSide = classSides[prefix]
                    dollar = prefix.lastIndexOf('$')
                }
            }
            if (classSide != null) {
                modified |= addLoaderAnnotation(node, classSide, isFabric)
            }

            if (node.fields != null) {
                for (FieldNode field : node.fields) {
                    String fieldSide = extractSide(field.visibleAnnotations)
                    if (fieldSide != null) {
                        modified |= addLoaderAnnotation(field, fieldSide, isFabric)
                    }
                }
            }

            if (node.methods != null) {
                Map<String, MethodNode> methodByKey = [:]
                Map<String, String> methodSides = [:]
                for (MethodNode method : node.methods) {
                    String key = method.name + method.desc
                    methodByKey[key] = method
                    String side = extractSide(method.visibleAnnotations)
                    if (side != null) {
                        methodSides[key] = side
                    }
                }

                // Propagate @SideExclusive to synthetic lambda methods referenced exclusively by side-exclusive methods
                if (!methodSides.isEmpty()) {
                    Map<String, Set<String>> lambdaCallers = [:].withDefault { new HashSet<String>() }
                    for (MethodNode method : node.methods) {
                        String callerKey = method.name + method.desc
                        for (AbstractInsnNode insn = method.instructions.first; insn != null; insn = insn.next) {
                            if (insn instanceof InvokeDynamicInsnNode) {
                                InvokeDynamicInsnNode indy = (InvokeDynamicInsnNode) insn
                                if (indy.bsmArgs != null) {
                                    for (Object arg : indy.bsmArgs) {
                                        if (arg instanceof Handle) {
                                            Handle h = (Handle) arg
                                            if (h.owner == node.name) {
                                                String targetKey = h.name + h.desc
                                                MethodNode target = methodByKey[targetKey]
                                                if (target != null && (target.access & Opcodes.ACC_SYNTHETIC) != 0) {
                                                    lambdaCallers[targetKey].add(callerKey)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    boolean changed = true
                    while (changed) {
                        changed = false
                        for (Map.Entry<String, Set<String>> entry : lambdaCallers.entrySet()) {
                            String targetKey = entry.key
                            if (methodSides.containsKey(targetKey)) continue
                            Set<String> callers = entry.value
                            if (callers.isEmpty()) continue
                            String inferred = null
                            boolean allMatch = true
                            for (String caller : callers) {
                                String callerSide = methodSides[caller]
                                if (callerSide == null) {
                                    allMatch = false
                                    break
                                }
                                if (inferred == null) {
                                    inferred = callerSide
                                } else if (inferred != callerSide) {
                                    allMatch = false
                                    break
                                }
                            }
                            if (allMatch && inferred != null) {
                                methodSides[targetKey] = inferred
                                changed = true
                            }
                        }
                    }
                }

                for (Map.Entry<String, String> entry : methodSides.entrySet()) {
                    MethodNode method = methodByKey[entry.key]
                    if (method != null) {
                        modified |= addLoaderAnnotation(method, entry.value, isFabric)
                    }
                }
            }

            if (modified) {
                ClassWriter writer = new ClassWriter(0)
                node.accept(writer)
                f.bytes = writer.toByteArray()
            }
        }
    }

    private static String extractSide(List<AnnotationNode> annotations) {
        if (annotations == null) return null
        for (AnnotationNode ann : annotations) {
            if (ann.desc == SIDE_EXCLUSIVE_DESC && ann.values != null) {
                for (int i = 0; i < ann.values.size() - 1; i += 2) {
                    if (ann.values[i] == 'value' && ann.values[i + 1] instanceof String[]) {
                        return ((String[]) ann.values[i + 1])[1]
                    }
                }
            }
        }
        return null
    }

    private static boolean addLoaderAnnotation(Object target, String side, boolean isFabric) {
        String targetDesc = isFabric ? FABRIC_ENV_DESC : NEOFORGE_ONLY_IN_DESC
        String enumDesc = isFabric ? FABRIC_ENV_TYPE_DESC : NEOFORGE_DIST_DESC
        String enumValue = isFabric
                ? (side == 'CLIENT' ? 'CLIENT' : 'SERVER')
                : (side == 'CLIENT' ? 'CLIENT' : 'DEDICATED_SERVER')

        // Fabric @Environment has CLASS retention (invisibleAnnotations); NeoForge @OnlyIn has RUNTIME retention (visibleAnnotations)
        List<AnnotationNode> list = isFabric ? target.invisibleAnnotations : target.visibleAnnotations
        if (list != null && list.any { it.desc == targetDesc }) {
            return false
        }
        AnnotationNode ann = new AnnotationNode(targetDesc)
        ann.values = ['value', [enumDesc, enumValue] as String[]]
        if (isFabric) {
            if (target.invisibleAnnotations == null) target.invisibleAnnotations = []
            target.invisibleAnnotations.add(ann)
        } else {
            if (target.visibleAnnotations == null) target.visibleAnnotations = []
            target.visibleAnnotations.add(ann)
        }
        return true
    }

}
