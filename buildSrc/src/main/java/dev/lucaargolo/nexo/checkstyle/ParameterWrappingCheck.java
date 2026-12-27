package dev.lucaargolo.nexo.checkstyle;

import com.puppycrawl.tools.checkstyle.api.AbstractCheck;
import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;

import java.util.ArrayList;
import java.util.List;

/**
 * Enforces consistent single-line vs. multi-line parameter wrapping on methods,
 * constructors, and records:
 * - Empty parameter lists must stay on a single line.
 * - Non-empty parameter lists must be either:
 *   1. All on one line (within maxSingleLineLength and maxSingleLineParameters), or
 *   2. Wrapped with '(' on the declaration line, each parameter on its own line,
 *      and ')' on its own line after the last parameter.
 * - Single-parameter lists that fit within maxSingleLineLength must not be wrapped.
 */
public class ParameterWrappingCheck extends AbstractCheck {

    private int maxSingleLineLength = 140;
    private int maxSingleLineParameters = 5;

    public void setMaxSingleLineLength(int maxSingleLineLength) {
        this.maxSingleLineLength = maxSingleLineLength;
    }

    public void setMaxSingleLineParameters(int maxSingleLineParameters) {
        this.maxSingleLineParameters = maxSingleLineParameters;
    }

    @Override
    public int[] getDefaultTokens() {
        return new int[]{
                TokenTypes.METHOD_DEF,
                TokenTypes.CTOR_DEF,
                TokenTypes.RECORD_DEF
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
        int containerType = ast.getType() == TokenTypes.RECORD_DEF
                ? TokenTypes.RECORD_COMPONENTS
                : TokenTypes.PARAMETERS;
        int itemType = ast.getType() == TokenTypes.RECORD_DEF
                ? TokenTypes.RECORD_COMPONENT_DEF
                : TokenTypes.PARAMETER_DEF;
        DetailAST container = ast.findFirstToken(containerType);
        List<DetailAST> params = new ArrayList<>();
        if (container != null) {
            for (DetailAST child = container.getFirstChild(); child != null; child = child.getNextSibling()) {
                if (child.getType() == itemType) {
                    params.add(child);
                }
            }
        }

        int openLine = lparen.getLineNo();
        int closeLine = rparen.getLineNo();

        if (params.isEmpty()) {
            if (openLine != closeLine) {
                log(lparen, "Empty parameter list must be on a single line.");
            }
            return;
        }

        if (openLine == closeLine) {
            int lineLength = getLine(openLine - 1).length();
            if (params.size() > maxSingleLineParameters) {
                log(lparen, "Parameter list has {0} parameters (max {1} on a single line); wrap one parameter per line.",
                        params.size(), maxSingleLineParameters);
            } else if (lineLength > maxSingleLineLength) {
                log(lparen, "Single-line parameter declaration is {0} chars (max {1}); wrap one parameter per line.",
                        lineLength, maxSingleLineLength);
            }
            return;
        }

        // Multi-line layout checks
        if (params.size() == 1) {
            int openLineLen = getLine(openLine - 1).length();
            int paramLineLen = getLine(minLine(params.get(0)) - 1).trim().length();
            int closeLineLen = getLine(closeLine - 1).trim().length();
            if (openLineLen + paramLineLen + closeLineLen <= maxSingleLineLength) {
                log(lparen, "Single-parameter list fits on one line (max {0} chars); do not wrap.",
                        maxSingleLineLength);
                return;
            }
        }

        int prevEndLine = openLine;
        for (DetailAST param : params) {
            int paramStart = minLine(param);
            int paramEnd = maxLine(param);
            if (paramStart <= prevEndLine) {
                if (prevEndLine == openLine) {
                    log(param, "First parameter in a multi-line parameter list must start on a new line after '('.");
                } else {
                    log(param, "Each parameter in a multi-line parameter list must be on its own line.");
                }
            }
            prevEndLine = paramEnd;
        }

        if (closeLine <= prevEndLine) {
            log(rparen, "Closing ')' of a multi-line parameter list must be on its own line.");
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
