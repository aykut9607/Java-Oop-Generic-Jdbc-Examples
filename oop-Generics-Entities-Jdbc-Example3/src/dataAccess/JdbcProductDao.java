package dataAccess;

import core.utilities.DataAccessException;
import core.utilities.DbHelper;
import entities.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcProductDao implements IProductDao{

    private DbHelper dbHelper;
    public JdbcProductDao(DbHelper dbHelper){
         this.dbHelper=dbHelper;
    }

    @Override
    public void add(Product product) {
        String sql="insert into product.products (category_id,name,price) values(?,?,?)";
        try(Connection connection= dbHelper.getConnection();
            PreparedStatement statement= connection.prepareStatement(sql)){
            statement.setInt(1,product.getCategoryId());
            statement.setString(2, product.getName());
            statement.setDouble(3, product.getPrice());
            statement.executeUpdate();
          }
        catch (SQLException e) {
            throw new DataAccessException("Veritabanda sorun olustu",e);
        }
    }

    @Override
    public void delete(Product product) {

    }

    @Override
    public void update(Product product) {

    }

    @Override
    public List<Product> getAll() {
        String sql="select * from products ";
        List<Product>products=new ArrayList<Product>();
        try(Connection connection= dbHelper.getConnection();
            Statement statement= connection.createStatement()){
            try(ResultSet resultSet= statement.executeQuery(sql)){
                while (resultSet.next()){
                    products.add(new Product(resultSet.getInt("id"),
                            resultSet.getInt("category_id"),
                            resultSet.getString("name"),
                            resultSet.getDouble("price")));
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("Veritabanında hata olustu",e);
        }

        return products;
    }

    @Override
    public List<Product> getProductsByCategoryId(int categoryId) {
        String sql="select * from products where category_id=?";
        List<Product>products=new ArrayList<Product>();
        try(Connection connection= dbHelper.getConnection();
            PreparedStatement statement= connection.prepareStatement(sql)){
            statement.setInt(1,categoryId);
            try(ResultSet resultSet= statement.executeQuery()){
            while (resultSet.next()){
                products.add(new Product(resultSet.getInt("id"),
                        resultSet.getInt("category_id"),
                        resultSet.getString("name"),
                        resultSet.getDouble("price")));
               }
            }
        } catch (SQLException e) {
            throw new DataAccessException("Veritabanında hata olustu",e);
        }

        return products;
    }
}
