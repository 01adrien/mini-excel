package excel.exceptions;

public class CircularRefErrorException extends RuntimeException {
    public CircularRefErrorException() {
        super(ErrorMsg.CIRCULAR_REF.toString());

    }
}
