package excel.exceptions;

public class EvaluationErrorException extends RuntimeException {
    public EvaluationErrorException() {
        super(ErrorMsg.VALUE.toString());
    }
}
