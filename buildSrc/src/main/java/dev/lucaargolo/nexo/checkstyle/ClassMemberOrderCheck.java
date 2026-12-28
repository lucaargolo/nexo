package dev.lucaargolo.nexo.checkstyle;

import com.puppycrawl.tools.checkstyle.api.AbstractCheck;
import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Enforces Nexo's class member ordering:
 * 1. Static fields (private -> package -> protected -> public)
 * 2. Static initializers
 * 3. Instance fields (public -> protected -> package -> private)
 * 4. Instance initializers
 * 5. Constructors (public -> protected -> package -> private)
 * 6. Non-static methods:
 *    a. Non-@Override getters/setters (in field declaration order, getter before setter)
 *    b. @Override getters/setters (in field declaration order, getter before setter)
 *    c. Other @Override methods (public -> protected -> package)
 *    d. Other non-static methods (public -> protected -> package -> private)
 * 7. Static methods:
 *    a. Static getters/setters (in static field declaration order, getter before setter)
 *    b. Other static methods (public -> protected -> package -> private)
 * 8. Inner types (public -> protected -> package -> private; then enum -> interface -> record -> class)
 */
public class ClassMemberOrderCheck extends AbstractCheck {

    @Override
    public int[] getDefaultTokens() {
        return new int[]{TokenTypes.OBJBLOCK};
    }

    @Override
    public int[] getAcceptableTokens() {
        return getDefaultTokens();
    }

    @Override
    public int[] getRequiredTokens() {
        return getDefaultTokens();
    }

    @Override
    public void visitToken(DetailAST objBlock) {
        DetailAST parent = objBlock.getParent();
        if (parent == null || parent.getType() == TokenTypes.LITERAL_NEW) {
            return;
        }
        boolean inInterface = parent.getType() == TokenTypes.INTERFACE_DEF || parent.getType() == TokenTypes.ANNOTATION_DEF;

        Map<String, Integer> staticFields = new LinkedHashMap<>();
        Map<String, Integer> instanceFields = new LinkedHashMap<>();
        collectFields(parent, objBlock, inInterface, staticFields, instanceFields);

        MemberRank previous = null;
        for (DetailAST child = objBlock.getFirstChild(); child != null; child = child.getNextSibling()) {
            MemberRank current = classify(child, inInterface, staticFields, instanceFields);
            if (current == null) {
                continue;
            }
            if (previous != null && current.compareTo(previous) < 0) {
                log(child, "{0} must appear before {1}.", current.description, previous.description);
            } else {
                previous = current;
            }
        }
    }

    private static void collectFields(
            DetailAST typeDef,
            DetailAST objBlock,
            boolean inInterface,
            Map<String, Integer> staticFields,
            Map<String, Integer> instanceFields
    ) {
        if (typeDef.getType() == TokenTypes.RECORD_DEF) {
            DetailAST components = typeDef.findFirstToken(TokenTypes.RECORD_COMPONENTS);
            if (components != null) {
                for (DetailAST comp = components.getFirstChild(); comp != null; comp = comp.getNextSibling()) {
                    if (comp.getType() == TokenTypes.RECORD_COMPONENT_DEF) {
                        DetailAST ident = comp.findFirstToken(TokenTypes.IDENT);
                        if (ident != null) {
                            instanceFields.putIfAbsent(ident.getText(), instanceFields.size());
                        }
                    }
                }
            }
        }
        for (DetailAST child = objBlock.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child.getType() == TokenTypes.VARIABLE_DEF) {
                DetailAST ident = child.findFirstToken(TokenTypes.IDENT);
                if (ident == null) {
                    continue;
                }
                boolean isStatic = inInterface || hasModifier(child, TokenTypes.LITERAL_STATIC);
                Map<String, Integer> target = isStatic ? staticFields : instanceFields;
                target.putIfAbsent(ident.getText(), target.size());
            }
        }
    }

    private static MemberRank classify(DetailAST node, boolean inInterface, Map<String, Integer> staticFields, Map<String, Integer> instanceFields) {
        return switch (node.getType()) {
            case TokenTypes.VARIABLE_DEF -> classifyField(node, inInterface);
            case TokenTypes.STATIC_INIT -> new MemberRank(1, 0, 0, 0, "Static initializer");
            case TokenTypes.INSTANCE_INIT -> new MemberRank(3, 0, 0, 0, "Instance initializer");
            case TokenTypes.CTOR_DEF, TokenTypes.COMPACT_CTOR_DEF -> classifyConstructor(node);
            case TokenTypes.METHOD_DEF -> classifyMethod(node, inInterface, staticFields, instanceFields);
            case TokenTypes.ENUM_DEF,
                 TokenTypes.INTERFACE_DEF,
                 TokenTypes.RECORD_DEF,
                 TokenTypes.CLASS_DEF,
                 TokenTypes.ANNOTATION_DEF -> classifyInnerType(node, inInterface);
            default -> null;
        };
    }

    private static MemberRank classifyField(DetailAST node, boolean inInterface) {
        String name = identName(node);
        boolean isStatic = inInterface || hasModifier(node, TokenTypes.LITERAL_STATIC);
        int vis = visibility(node, inInterface);
        if (isStatic) {
            // private (0) -> package (1) -> protected (2) -> public (3)
            int reversedVis = 3 - vis;
            return new MemberRank(0, reversedVis, 0, 0, "Static field '" + name + "' (" + visibilityName(vis) + ")");
        }
        return new MemberRank(2, vis, 0, 0, "Instance field '" + name + "' (" + visibilityName(vis) + ")");
    }

    private static MemberRank classifyConstructor(DetailAST node) {
        int vis = visibility(node, false);
        return new MemberRank(4, vis, 0, 0, "Constructor (" + visibilityName(vis) + ")");
    }

    private static MemberRank classifyMethod(DetailAST node, boolean inInterface, Map<String, Integer> staticFields, Map<String, Integer> instanceFields) {
        String name = identName(node);
        boolean isStatic = hasModifier(node, TokenTypes.LITERAL_STATIC);
        boolean isOverride = hasOverrideAnnotation(node);
        int vis = visibility(node, inInterface);
        int paramCount = countParameters(node);
        boolean isVoid = isVoidReturn(node);
        boolean isBoolean = isBooleanReturn(node);

        Map<String, Integer> fields = isStatic ? staticFields : instanceFields;
        AccessorMatch accessor = matchAccessor(name, paramCount, isVoid, isBoolean, fields);

        if (!isStatic) {
            if (accessor != null) {
                int subSection = isOverride ? 1 : 0;
                String kind = accessor.isSetter ? "setter" : "getter";
                String prefix = isOverride ? "@Override " : "";
                return new MemberRank(5, subSection, accessor.fieldIndex, accessor.isSetter ? 1 : 0,
                        prefix + kind + " '" + name + "' for field '" + accessor.fieldName + "'");
            }
            if (isOverride) {
                return new MemberRank(5, 2, vis, 0, "@Override method '" + name + "' (" + visibilityName(vis) + ")");
            }
            return new MemberRank(5, 3, vis, 0, "Method '" + name + "' (" + visibilityName(vis) + ")");
        } else {
            if (accessor != null) {
                String kind = accessor.isSetter ? "static setter" : "static getter";
                return new MemberRank(6, 0, accessor.fieldIndex, accessor.isSetter ? 1 : 0,
                        kind + " '" + name + "' for static field '" + accessor.fieldName + "'");
            }
            return new MemberRank(6, 1, vis, 0, "Static method '" + name + "' (" + visibilityName(vis) + ")");
        }
    }

    private static MemberRank classifyInnerType(DetailAST node, boolean inInterface) {
        String name = identName(node);
        int vis = visibility(node, inInterface);
        int kindRank = switch (node.getType()) {
            case TokenTypes.ENUM_DEF -> 0;
            case TokenTypes.INTERFACE_DEF -> 1;
            case TokenTypes.RECORD_DEF -> 2;
            case TokenTypes.CLASS_DEF -> 3;
            default -> 4;
        };
        String kindName = switch (node.getType()) {
            case TokenTypes.ENUM_DEF -> "enum";
            case TokenTypes.INTERFACE_DEF -> "interface";
            case TokenTypes.RECORD_DEF -> "record";
            case TokenTypes.CLASS_DEF -> "class";
            default -> "annotation";
        };
        return new MemberRank(7, vis, kindRank, 0, "Inner " + kindName + " '" + name + "' (" + visibilityName(vis) + ")");
    }

    private static AccessorMatch matchAccessor(String methodName, int paramCount, boolean isVoid, boolean isBoolean, Map<String, Integer> fields) {
        if (fields.isEmpty()) {
            return null;
        }
        if (paramCount == 0 && !isVoid) {
            Integer direct = fields.get(methodName);
            if (direct != null) {
                return new AccessorMatch(methodName, direct, false);
            }
            if (methodName.startsWith("get") && methodName.length() > 3 && Character.isUpperCase(methodName.charAt(3))) {
                String candidate = decapitalize(methodName.substring(3));
                Integer idx = fields.get(candidate);
                if (idx != null) {
                    return new AccessorMatch(candidate, idx, false);
                }
            }
            if (isBoolean && methodName.startsWith("is") && methodName.length() > 2 && Character.isUpperCase(methodName.charAt(2))) {
                String candidate = decapitalize(methodName.substring(2));
                Integer idx = fields.get(candidate);
                if (idx != null) {
                    return new AccessorMatch(candidate, idx, false);
                }
            }
        } else if (paramCount == 1) {
            Integer direct = fields.get(methodName);
            if (direct != null) {
                return new AccessorMatch(methodName, direct, true);
            }
            if (methodName.startsWith("set") && methodName.length() > 3 && Character.isUpperCase(methodName.charAt(3))) {
                String candidate = decapitalize(methodName.substring(3));
                Integer idx = fields.get(candidate);
                if (idx != null) {
                    return new AccessorMatch(candidate, idx, true);
                }
            }
        }
        return null;
    }

    private static String decapitalize(String s) {
        if (s.isEmpty()) {
            return s;
        }
        return Character.toLowerCase(s.charAt(0)) + s.substring(1);
    }

    private static int visibility(DetailAST node, boolean defaultPublic) {
        if (hasModifier(node, TokenTypes.LITERAL_PUBLIC)) {
            return 0;
        }
        if (hasModifier(node, TokenTypes.LITERAL_PROTECTED)) {
            return 1;
        }
        if (hasModifier(node, TokenTypes.LITERAL_PRIVATE)) {
            return 3;
        }
        return defaultPublic ? 0 : 2;
    }

    private static String visibilityName(int vis) {
        return switch (vis) {
            case 0 -> "public";
            case 1 -> "protected";
            case 2 -> "package-private";
            default -> "private";
        };
    }

    private static boolean hasModifier(DetailAST node, int modifierToken) {
        DetailAST modifiers = node.findFirstToken(TokenTypes.MODIFIERS);
        return modifiers != null && modifiers.findFirstToken(modifierToken) != null;
    }

    private static boolean hasOverrideAnnotation(DetailAST node) {
        DetailAST modifiers = node.findFirstToken(TokenTypes.MODIFIERS);
        if (modifiers == null) {
            return false;
        }
        for (DetailAST child = modifiers.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child.getType() == TokenTypes.ANNOTATION) {
                DetailAST ident = child.findFirstToken(TokenTypes.IDENT);
                if (ident != null && "Override".equals(ident.getText())) {
                    return true;
                }
                DetailAST dot = child.findFirstToken(TokenTypes.DOT);
                if (dot != null && dot.getLastChild() != null && "Override".equals(dot.getLastChild().getText())) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int countParameters(DetailAST methodDef) {
        DetailAST params = methodDef.findFirstToken(TokenTypes.PARAMETERS);
        if (params == null) {
            return 0;
        }
        int count = 0;
        for (DetailAST child = params.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child.getType() == TokenTypes.PARAMETER_DEF) {
                count++;
            }
        }
        return count;
    }

    private static boolean isVoidReturn(DetailAST methodDef) {
        DetailAST type = methodDef.findFirstToken(TokenTypes.TYPE);
        return type != null && type.findFirstToken(TokenTypes.LITERAL_VOID) != null;
    }

    private static boolean isBooleanReturn(DetailAST methodDef) {
        DetailAST type = methodDef.findFirstToken(TokenTypes.TYPE);
        if (type == null) {
            return false;
        }
        if (type.findFirstToken(TokenTypes.LITERAL_BOOLEAN) != null) {
            return true;
        }
        DetailAST ident = type.findFirstToken(TokenTypes.IDENT);
        return ident != null && "Boolean".equals(ident.getText());
    }

    private static String identName(DetailAST node) {
        DetailAST ident = node.findFirstToken(TokenTypes.IDENT);
        return ident != null ? ident.getText() : "<unknown>";
    }

    private record AccessorMatch(String fieldName, int fieldIndex, boolean isSetter) {
    }

    private record MemberRank(int section, int subSection, int subOrder, int tieBreaker, String description) implements Comparable<MemberRank> {

        @Override
        public int compareTo(MemberRank other) {
            int cmp = Integer.compare(this.section, other.section);
            if (cmp != 0) {
                return cmp;
            }
            cmp = Integer.compare(this.subSection, other.subSection);
            if (cmp != 0) {
                return cmp;
            }
            cmp = Integer.compare(this.subOrder, other.subOrder);
            if (cmp != 0) {
                return cmp;
            }
            return Integer.compare(this.tieBreaker, other.tieBreaker);
        }

    }

}
