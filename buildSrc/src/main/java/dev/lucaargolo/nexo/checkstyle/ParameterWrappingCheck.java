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
 *   1. All on one line (within maxSingleLineLength), or
 *   2. Wrapped with '(' on the declaration line, each parameter on its own line
 *      (except intentional groups of unannotated parameters sharing the same
 *      primitive type, within maxSingleLineLength), and ')' on its own line
 *      after the last parameter.
 * - Parameter lists that fit within maxSingleLineLength must not be wrapped.
 */
public class ParameterWrappingCheck extends AbstractCheck {

    private int maxSingleLineLength = 165;

    public void setMaxSingleLineLength(int maxSingleLineLength) {
        this.maxSingleLineLength = maxSingleLineLength;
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
            if (lineLength > maxSingleLineLength) {
                log(lparen, "Single-line parameter declaration is {0} chars (max {1}); wrap one parameter per line.",
                        lineLength, maxSingleLineLength);
            }
            return;
        }

        // Multi-line layout checks
        boolean canCollapse = true;
        String openText = getLine(openLine - 1);
        String closeText = getLine(closeLine - 1).trim();
        if (openText.contains("//") || openText.contains("/*")) {
            canCollapse = false;
        }
        int collapsedLength = openText.length() + closeText.length();
        int countedLines = 0;
        int lastCountedLine = -1;
        for (int i = 0; i < params.size() && canCollapse; i++) {
            DetailAST param = params.get(i);
            int paramStart = minLine(param);
            int paramEnd = maxLine(param);
            if (paramStart != paramEnd) {
                canCollapse = false;
                break;
            }
            if (paramStart == lastCountedLine) {
                continue;
            }
            lastCountedLine = paramStart;
            String lineText = getLine(paramStart - 1).trim();
            if (lineText.contains("//") || lineText.contains("/*")) {
                canCollapse = false;
                break;
            }
            collapsedLength += lineText.length();
            if (countedLines > 0) {
                collapsedLength += 1;
            }
            countedLines++;
        }
        if (canCollapse && collapsedLength <= maxSingleLineLength) {
            log(lparen, "Parameter list fits on one line ({0} chars, max {1}); do not wrap.",
                    collapsedLength, maxSingleLineLength);
            return;
        }

        int prevEndLine = openLine;
        int groupLine = -1;
        int groupPrimitiveType = -1;
        int lastCheckedGroupedLine = -1;
        for (DetailAST param : params) {
            int paramStart = minLine(param);
            int paramEnd = maxLine(param);
            int primType = paramStart == paramEnd ? primitiveTypeToken(param) : -1;
            if (paramStart <= prevEndLine) {
                if (prevEndLine == openLine) {
                    log(param, "First parameter in a multi-line parameter list must start on a new line after '('.");
                } else if (paramStart != groupLine || primType == -1 || primType != groupPrimitiveType) {
                    log(param, "Each parameter in a multi-line parameter list must be on its own line, "
                            + "unless grouping unannotated parameters of the same primitive type.");
                } else if (paramStart != lastCheckedGroupedLine) {
                    lastCheckedGroupedLine = paramStart;
                    int lineLength = getLine(paramStart - 1).length();
                    if (lineLength > maxSingleLineLength) {
                        log(param, "Grouped parameter line is {0} chars (max {1}).",
                                lineLength, maxSingleLineLength);
                    }
                }
            } else {
                groupLine = paramStart;
                groupPrimitiveType = primType;
            }
            prevEndLine = Math.max(prevEndLine, paramEnd);
        }

        if (closeLine <= prevEndLine) {
            log(rparen, "Closing ')' of a multi-line parameter list must be on its own line.");
        }
    }

    private static int primitiveTypeToken(DetailAST param) {
        if (param.findFirstToken(TokenTypes.ELLIPSIS) != null) {
            return -1;
        }
        DetailAST modifiers = param.findFirstToken(TokenTypes.MODIFIERS);
        if (modifiers != null && modifiers.findFirstToken(TokenTypes.ANNOTATION) != null) {
            return -1;
        }
        DetailAST annotations = param.findFirstToken(TokenTypes.ANNOTATIONS);
        if (annotations != null && annotations.findFirstToken(TokenTypes.ANNOTATION) != null) {
            return -1;
        }
        DetailAST type = param.findFirstToken(TokenTypes.TYPE);
        if (type == null || type.getChildCount() != 1) {
            return -1;
        }
        int tokenType = type.getFirstChild().getType();
        return switch (tokenType) {
            case TokenTypes.LITERAL_BOOLEAN,
                    TokenTypes.LITERAL_BYTE,
                    TokenTypes.LITERAL_CHAR,
                    TokenTypes.LITERAL_SHORT,
                    TokenTypes.LITERAL_INT,
                    TokenTypes.LITERAL_LONG,
                    TokenTypes.LITERAL_FLOAT,
                    TokenTypes.LITERAL_DOUBLE -> tokenType;
            default -> -1;
        };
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
