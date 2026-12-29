package dev.lucaargolo.nexo.checkstyle;

import com.puppycrawl.tools.checkstyle.api.AbstractCheck;
import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.FullIdent;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Disallows inline fully-qualified class names unless their simple name collides with an
 * explicit import in the same file. When a Nexo class collides with a non-Nexo class,
 * the Nexo class must be imported and the non-Nexo class must be fully qualified.
 */
public class NoFullyQualifiedClassNameCheck extends AbstractCheck {

    private static final String NEXO_PACKAGE_PREFIX = "dev.lucaargolo.nexo.";

    private static final Set<String> PACKAGE_ROOTS = Set.of(
            "java", "javax", "jakarta", "jdk", "sun",
            "net", "com", "org", "dev", "io", "it", "de", "me", "mcp", "mojang"
    );

    private final Map<String, String> importedBySimpleName = new HashMap<>();

    @Override
    public int[] getDefaultTokens() {
        return new int[]{TokenTypes.IMPORT, TokenTypes.DOT};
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
    public void beginTree(DetailAST rootAST) {
        importedBySimpleName.clear();
    }

    @Override
    public void visitToken(DetailAST ast) {
        if (ast.getType() == TokenTypes.IMPORT) {
            recordImport(ast);
            return;
        }
        checkDot(ast);
    }

    private void recordImport(DetailAST importAst) {
        DetailAST nameAst = importAst.getFirstChild();
        if (nameAst == null) {
            return;
        }
        String fullName = FullIdent.createFullIdent(nameAst).getText();
        if (fullName.endsWith(".*")) {
            return;
        }
        int lastDot = fullName.lastIndexOf('.');
        if (lastDot > 0 && lastDot + 1 < fullName.length()) {
            String simpleName = fullName.substring(lastDot + 1);
            importedBySimpleName.put(simpleName, fullName);
        }
    }

    private void checkDot(DetailAST dot) {
        if (isInsidePackageOrImport(dot)) {
            return;
        }
        DetailAST first = dot.getFirstChild();
        DetailAST second = first != null ? first.getNextSibling() : null;
        if (first == null || second == null || first.getType() != TokenTypes.IDENT || second.getType() != TokenTypes.IDENT) {
            return;
        }
        String root = first.getText();
        String secondText = second.getText();
        if (!PACKAGE_ROOTS.contains(root) || secondText.isEmpty() || !Character.isLowerCase(secondText.charAt(0))) {
            return;
        }

        StringBuilder fqn = new StringBuilder(root).append('.').append(secondText);
        String simpleName = null;
        DetailAST current = dot.getParent();
        while (current != null && current.getType() == TokenTypes.DOT) {
            DetailAST right = current.getLastChild();
            if (right == null || right.getType() != TokenTypes.IDENT) {
                break;
            }
            String segment = right.getText();
            fqn.append('.').append(segment);
            if (!segment.isEmpty() && Character.isUpperCase(segment.charAt(0))) {
                simpleName = segment;
                break;
            }
            current = current.getParent();
        }
        if (simpleName == null) {
            return;
        }

        String fullName = fqn.toString();
        String imported = importedBySimpleName.get(simpleName);
        if (imported == null || imported.equals(fullName)) {
            log(dot, "Avoid inline fully-qualified class name ''{0}''; use an import statement instead.", fullName);
            return;
        }
        boolean fqnIsNexo = fullName.startsWith(NEXO_PACKAGE_PREFIX);
        boolean importedIsNexo = imported.startsWith(NEXO_PACKAGE_PREFIX);
        if (fqnIsNexo && !importedIsNexo) {
            log(dot, "Import Nexo class ''{0}'' and fully qualify ''{1}'' instead.", fullName, imported);
        }
    }

    private static boolean isInsidePackageOrImport(DetailAST ast) {
        DetailAST parent = ast.getParent();
        while (parent != null) {
            int type = parent.getType();
            if (type == TokenTypes.PACKAGE_DEF || type == TokenTypes.IMPORT || type == TokenTypes.STATIC_IMPORT) {
                return true;
            }
            parent = parent.getParent();
        }
        return false;
    }

}
