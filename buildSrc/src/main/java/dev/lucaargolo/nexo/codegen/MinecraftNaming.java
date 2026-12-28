package dev.lucaargolo.nexo.codegen;

import java.util.Locale;
import java.util.Map;
import java.util.Set;

final class MinecraftNaming {

    private static final Map<String, String> KEYWORD_REMAPS = Map.ofEntries(
            Map.entry("default", "standard"),
            Map.entry("break", "destroy"),
            Map.entry("void", "empty"),
            Map.entry("null", "none"),
            Map.entry("new", "fresh"),
            Map.entry("class", "kind"),
            Map.entry("switch", "toggle"),
            Map.entry("continue", "resume"),
            Map.entry("return", "back"),
            Map.entry("short", "brief"),
            Map.entry("long", "lengthy"),
            Map.entry("double", "dual"),
            Map.entry("float", "floating"),
            Map.entry("static", "still"),
            Map.entry("final", "end"),
            Map.entry("native", "builtin"),
            Map.entry("public", "open"),
            Map.entry("private", "closed"),
            Map.entry("protected", "guarded"),
            Map.entry("package", "bundle"),
            Map.entry("import", "bring"),
            Map.entry("super", "parent"),
            Map.entry("this", "self"),
            Map.entry("try", "attempt"),
            Map.entry("catch", "grab"),
            Map.entry("throw", "toss"),
            Map.entry("while", "during"),
            Map.entry("for", "loop"),
            Map.entry("if", "when"),
            Map.entry("else", "otherwise"),
            Map.entry("case", "variant"),
            Map.entry("true", "yes"),
            Map.entry("false", "no")
    );

    private static final Set<String> JAVA_KEYWORDS = Set.of(
            "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const",
            "continue", "default", "do", "double", "else", "enum", "extends", "final", "finally", "float",
            "for", "goto", "if", "implements", "import", "instanceof", "int", "interface", "long", "native",
            "new", "package", "private", "protected", "public", "return", "short", "static", "strictfp",
            "super", "switch", "synchronized", "this", "throw", "throws", "transient", "try", "void",
            "volatile", "while", "true", "false", "null"
    );

    private MinecraftNaming() {

    }

    static String toMethodName(String id) {
        String[] parts = id.split("[^a-zA-Z0-9]+");
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty()) {
                continue;
            }
            if (sb.isEmpty()) {
                sb.append(part.toLowerCase(Locale.ROOT));
            } else {
                sb.append(Character.toUpperCase(part.charAt(0)));
                if (part.length() > 1) {
                    sb.append(part.substring(1).toLowerCase(Locale.ROOT));
                }
            }
        }
        String name = sb.toString();
        if (name.isEmpty() || Character.isDigit(name.charAt(0))) {
            name = "_" + name;
        }
        if (KEYWORD_REMAPS.containsKey(name)) {
            name = KEYWORD_REMAPS.get(name);
        } else if (JAVA_KEYWORDS.contains(name)) {
            name = name + "_";
        }
        return name;
    }

}
