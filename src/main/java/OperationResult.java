public class OperationResult {

    public boolean success;
    public String code;
    public String message;

    public OperationResult(boolean success,
                           String code,
                           String message) {
        this.success = success;
        this.code = code;
        this.message = message;
    }
}