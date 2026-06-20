package dataAccess;
import core.exceptions.CustomerAlreadyExistsException;
import core.exceptions.DataAccessException;
import core.utilities.DbHelper;
import entities.Customer;

import java.sql.*;
import java.util.List;

public class JdbcCustomerDao implements ICustomerDao {

    private DbHelper dbHelper;

    public JdbcCustomerDao(DbHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    @Override
    public boolean checkNationalIdExists(String nationalId) {
        String sql = "SELECT count(*) FROM customers WHERE national_id = ?";
        try(Connection connection= dbHelper.getConnection();
            PreparedStatement statement=connection.prepareStatement(sql)) {
            statement.setString(1, nationalId);
            try (ResultSet resultSet= statement.executeQuery()){
                if (resultSet.next()){
                    int count=resultSet.getInt(1);
                    return count>0;//bu bir karsılastırmadır.true veya false doner.
                    //eger 1>0 ise true donecek yani tc var dicek değilse false donecek.
                }
            }
        }
        catch (SQLException e){
            throw new DataAccessException("veritabanına baglanırken hata olustu",e);
        }
        return false;//burda da kanıtlanana kadar false don mantıgı vardır.metot return etmesi gerektiğinden otomatik false attık
        //zaten yukarıdaki metotu calıstırmazsa false olması lazım ki ekleme olabilsin
    }

    @Override
    public void add(Customer customer) {
        String sql = "insert into logger.customers (id,national_id,full_name) values(?,?,?) ";
       try(Connection connection= dbHelper.getConnection();
        PreparedStatement statement=connection.prepareStatement(sql)){
           statement.setInt(1, customer.getId());
           statement.setString(2, customer.getNationalId());
           statement.setString(3, customer.getFullName());
           statement.executeUpdate();
       }
       catch (SQLException e){
           throw new DataAccessException("veritabanına baglanırken hata olustu",e);
       }
    }

    @Override
    public void delete(Customer customer) {
        String sql = "delete from logger.customers where national_id=? ";

        try (Connection  connection = dbHelper.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, customer.getNationalId());
            statement.executeUpdate();
        }
        catch (SQLException e){
            throw new DataAccessException("veritabanında sorun yasandı",e);
        }
    }

    @Override
    public void update(Customer customer) {

    }

    @Override
    public List<Customer> getAll() {
        return List.of();
    }
}
