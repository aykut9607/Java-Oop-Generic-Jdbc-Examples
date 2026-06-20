package core.utilities.result;

public abstract class Result {

    private String message;
    private boolean success;

    public Result(boolean success,String message) {
        this.success = success;
        this.message = message;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMessage(String message) {this.message = message;}
    public boolean isSuccess() {return success;}

    public Result(boolean success) {this.success = success;}
    public String getMessage() {return message;}




}
