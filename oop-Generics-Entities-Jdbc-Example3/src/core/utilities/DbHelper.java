package core.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbHelper {

    private String connectionUrl="jdbc:mysql://localhost:3306/product";
    private String userName="root";
    private String password="asd123";

    public Connection getConnection(){

        try{
          return DriverManager.getConnection(connectionUrl,userName,password);
         }
        catch (SQLException e) {
            throw new DataAccessException("Veribanına baglanırken hata olustu!",e);
        }
    }
}
