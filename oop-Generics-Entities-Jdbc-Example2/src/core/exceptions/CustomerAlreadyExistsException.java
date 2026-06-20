package core.exceptions;

import java.sql.SQLException;

public class CustomerAlreadyExistsException extends RuntimeException {

    public CustomerAlreadyExistsException(String message,Throwable cause){
        super(message,cause);
    }
}
