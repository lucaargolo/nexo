package dev.lucaargolo.nexo.checkstyle;

import com.puppycrawl.tools.checkstyle.api.AbstractCheck;
import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;

/**
 * Enforces consistent single-line vs. multi-line wrapping on 'if' and 'while'
 * conditions based on maxSingleLineLength.
 */
public class ConditionWrappingCheck extends AbstractCheck {

    private int maxSingleLineLength = 165;

    public void setMaxSingleLineLength(int maxSingleLineLength) {
        this.maxSingleLineLength = maxSingleLineLength;
    }

    @Override
    public int[] getDefaultTokens() {
        return new int[]{
            TokenTypes.LITERAL_IF,
            TokenTypes.LITERAL_WHILE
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
        DetailAST lparen = ast.findFirstToken(TokenTypes.LPAREN);
        DetailAST rparen = ast.findFirstToken(TokenTypes.RPAREN);
        if (lparen == null || rparen == null) {
            return;
        }

        int openLine = lparen.getLineNo();
        int closeLine = rparen.getLineNo();

        if (openLine == closeLine) {
            int lineLength = getLine(openLine - 1).length();
            if (lineLength > maxSingleLineLength) {
                log(lparen, "Condition line is {0} chars (max {1}); wrap condition.",
                        lineLength, maxSingleLineLength);
            }
            return;
        }

        for (int line = openLine; line <= closeLine; line++) {
            String text = getLine(line - 1);
            if (text.contains("//") || text.contains("/*")) {
                return;
            }
        }

        StringBuilder collapsed = new StringBuilder(stripTrailing(getLine(openLine - 1)));
        for (int line = openLine + 1; line <= closeLine; line++) {
            String trimmed = getLine(line - 1).trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            boolean needsSpace = !collapsed.isEmpty()
                    && collapsed.charAt(collapsed.length() - 1) != '('
                    && !trimmed.startsWith(")");
            if (needsSpace) {
                collapsed.append(' ');
            }
            collapsed.append(trimmed);
        }

        if (collapsed.length() <= maxSingleLineLength) {
            log(lparen, "Condition fits on one line ({0} chars, max {1}); do not wrap.",
                    collapsed.length(), maxSingleLineLength);
        }
    }

    private static String stripTrailing(String s) {
        int end = s.length();
        while (end > 0 && Character.isWhitespace(s.charAt(end - 1))) {
            end--;
        }
        return s.substring(0, end);
    }

}
