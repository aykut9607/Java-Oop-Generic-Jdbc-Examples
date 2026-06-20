package core.utilities;

public class CategoryLimitExceedException extends RuntimeException{

    public CategoryLimitExceedException(String message,Throwable cause){
        super(message,cause);
    }
}
