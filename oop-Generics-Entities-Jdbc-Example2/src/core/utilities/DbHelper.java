package core.utilities;

import core.exceptions.DataAccessException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbHelper {

    private String connectionUrl="jdbc:mysql://localhost:3306/logger";
    private String userName="root";
    private String password="asd123";


    public Connection getConnection(){
        try {
           return DriverManager.getConnection(connectionUrl,userName,password);
        }
        catch (SQLException e){
            throw  new DataAccessException("veritabanına baglanırken hata oldu",e);
        }
    }
}
