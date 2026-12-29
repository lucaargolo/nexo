package dev.lucaargolo.nexo.checkstyle;

import com.puppycrawl.tools.checkstyle.api.AbstractCheck;
import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;

/**
 * Disallows empty multi-line '{}' blocks (methods, constructors, lambdas,
 * classes, records, interfaces, catch/control blocks) unless they contain a comment.
 */
public class EmptyBlockSingleLineCheck extends AbstractCheck {

    @Override
    public int[] getDefaultTokens() {
        return new int[]{
            TokenTypes.SLIST,
            TokenTypes.OBJBLOCK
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
        DetailAST open;
        DetailAST close;
        if (ast.getType() == TokenTypes.SLIST) {
            if (ast.getChildCount() != 1) {
                return;
            }
            open = ast;
            close = ast.findFirstToken(TokenTypes.RCURLY);
        } else {
            if (ast.getChildCount() != 2) {
                return;
            }
            open = ast.findFirstToken(TokenTypes.LCURLY);
            close = ast.findFirstToken(TokenTypes.RCURLY);
        }
        if (open == null || close == null) {
            return;
        }
        int openLine = open.getLineNo();
        int closeLine = close.getLineNo();
        if (openLine == closeLine) {
            return;
        }
        for (int line = openLine; line <= closeLine; line++) {
            String text = getLine(line - 1);
            if (text.contains("//") || text.contains("/*")) {
                return;
            }
        }
        log(open, "Empty block '{}' must be on a single line.");
    }

}
