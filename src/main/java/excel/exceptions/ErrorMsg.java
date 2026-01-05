package excel.exceptions;

public enum ErrorMsg {
    SYNTAX("#SYNTAX_ERROR"),
    VALUE("#VALUE_ERROR"),
    CIRCULAR_REF("#CIRCULAR_REF_ERROR");

    private final String message;

    ErrorMsg(String message) {
        this.message = message;
    }

    public static ErrorMsg from(String value) {
        for (ErrorMsg error : values()) {
            if (error.message.equalsIgnoreCase(value)) {
                return error;
            }
        }
        throw new RuntimeException("Unknown error: " + value);
    }

    @Override
    public String toString() {
        return message;
    }
}
