package dev.lucaargolo.nexo.checkstyle;

import com.puppycrawl.tools.checkstyle.api.AbstractCheck;
import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Prevents unnecessarily wrapped multi-line argument lists on method and
 * constructor calls when all arguments are single-line, ungrouped (one per
 * line), and the collapsed call fits within maxSingleLineLength.
 * Calls with grouped multi-argument lines (such as Map.of key/value pairs or
 * vertex attribute rows) are preserved.
 */
public class ArgumentWrappingCheck extends AbstractCheck {

    private int maxSingleLineLength = 165;

    public void setMaxSingleLineLength(int maxSingleLineLength) {
        this.maxSingleLineLength = maxSingleLineLength;
    }

    @Override
    public int[] getDefaultTokens() {
        return new int[]{
            TokenTypes.METHOD_CALL,
            TokenTypes.LITERAL_NEW,
            TokenTypes.CTOR_CALL,
            TokenTypes.SUPER_CTOR_CALL
        };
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
    public void visitToken(DetailAST ast) {
        if (ast.getType() == TokenTypes.LITERAL_NEW && ast.findFirstToken(TokenTypes.OBJBLOCK) != null) {
            return;
        }
        DetailAST lparen = ast.getType() == TokenTypes.METHOD_CALL
                ? ast
                : ast.findFirstToken(TokenTypes.LPAREN);
        DetailAST rparen = ast.findFirstToken(TokenTypes.RPAREN);
        if (lparen == null || rparen == null) {
            return;
        }

        int openLine = lparen.getLineNo();
        int closeLine = rparen.getLineNo();
        if (openLine == closeLine) {
            return;
        }

        DetailAST elist = ast.findFirstToken(TokenTypes.ELIST);
        List<DetailAST> args = new ArrayList<>();
        if (elist != null) {
            for (DetailAST child = elist.getFirstChild(); child != null; child = child.getNextSibling()) {
                if (child.getType() != TokenTypes.COMMA) {
                    args.add(child);
                }
            }
        }

        if (args.isEmpty()) {
            log(lparen, "Empty argument list must be on a single line.");
            return;
        }

        // Only inspect calls where '(' is at the end of openLine and ')' starts closeLine
        String openText = getLine(openLine - 1);
        String closeText = getLine(closeLine - 1).trim();
        if (!openText.trim().endsWith("(") || !closeText.startsWith(")")) {
            return;
        }
        if (openText.contains("//") || openText.contains("/*")) {
            return;
        }

        Map<Integer, Integer> argsPerLine = new HashMap<>();
        int collapsedLength = openText.length() + closeText.length();
        int countedLines = 0;
        int lastCountedLine = -1;
        for (DetailAST arg : args) {
            int argStart = minLine(arg);
            int argEnd = maxLine(arg);
            if (argStart != argEnd) {
                return;
            }
            if (argStart <= openLine || argEnd >= closeLine) {
                return;
            }
            int countOnLine = argsPerLine.merge(argStart, 1, Integer::sum);
            if (countOnLine >= 2) {
                // Intentional multi-argument grouping (e.g. Map.of pairs, vertex attributes)
                return;
            }
            if (argStart == lastCountedLine) {
                continue;
            }
            lastCountedLine = argStart;
            String lineText = getLine(argStart - 1).trim();
            if (lineText.contains("//") || lineText.contains("/*")) {
                return;
            }
            collapsedLength += lineText.length();
            if (countedLines > 0) {
                collapsedLength += 1;
            }
            countedLines++;
        }

        if (collapsedLength <= maxSingleLineLength) {
            log(lparen, "Argument list fits on one line ({0} chars, max {1}); do not wrap.",
                    collapsedLength, maxSingleLineLength);
        }
    }

    private static int minLine(DetailAST node) {
        int min = node.getLineNo();
        for (DetailAST child = node.getFirstChild(); child != null; child = child.getNextSibling()) {
            min = Math.min(min, minLine(child));
        }
        return min;
    }

    private static int maxLine(DetailAST node) {
        int max = node.getLineNo();
        for (DetailAST child = node.getFirstChild(); child != null; child = child.getNextSibling()) {
            max = Math.max(max, maxLine(child));
        }
        return max;
    }

}
