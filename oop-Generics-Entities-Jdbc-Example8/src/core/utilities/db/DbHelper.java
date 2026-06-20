package core.utilities.db;

import core.utilities.DataAccessException;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbHelper {

    private String connectionUrl="jdbc:mysql://localhost:3306/banka";
    private String userName="root";
    private String password="asd123";

    public Connection getConnection(){
        try{
            Connection connection= DriverManager.getConnection(connectionUrl,userName,password);
            return connection;

        }
        catch (SQLException e) {
            throw new DataAccessException("Veritabanına baglantıda sorun olustu",e);
        }

    }
}
