package excel.exceptions;

public class SyntaxErrorException extends RuntimeException {
    public SyntaxErrorException() {
        super(ErrorMsg.SYNTAX.toString());
    }
}
