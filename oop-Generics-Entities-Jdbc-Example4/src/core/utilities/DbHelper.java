package core.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbHelper {

    private String connectionUrl="jdbc:mysql://localhost:3306/cargo";
    private String userName="root";
    private String password="asd123";

    public Connection getConnection(){
        try {
            System.out.println("veritabanına baglandı");
            return DriverManager.getConnection(connectionUrl,userName,password);
        }
        catch (SQLException e){
            throw new DataAccessException("Veritabanına baglanırken hata olustu");
        }
    }
}
