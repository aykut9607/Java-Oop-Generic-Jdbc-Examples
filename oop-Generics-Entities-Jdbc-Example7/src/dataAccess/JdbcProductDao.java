    package dataAccess;

    import core.IEntityRepository;
    import core.utilities.DataAccessException;
    import core.utilities.db.DbHelper;
    import entities.Product;

    import java.sql.Connection;
    import java.sql.PreparedStatement;
    import java.sql.ResultSet;
    import java.sql.SQLException;
    import java.util.ArrayList;
    import java.util.List;

    public class JdbcProductDao implements IProductDao {

        private DbHelper dbHelper;

        public JdbcProductDao(DbHelper helper){
            this.dbHelper=helper;
        }

        @Override
        public void add(Product product) {
            String sql ="insert into products(name,stock_count) values(?,?)";
            try(Connection connection= dbHelper.getConnection();
                PreparedStatement statement= connection.prepareStatement(sql)){
                statement.setString(1, product.getName());
                statement.setInt(2, product.getStockCount());
                statement.executeUpdate();

            } catch (SQLException e) {
                throw new DataAccessException("Veritabanında hata olustu",e);
            }
        }

        @Override
        public Product getProductById(int productId) {
            String sql="select * from products where product_id=?";
           Product product=null;
            try(Connection connection= dbHelper.getConnection();
            PreparedStatement statement= connection.prepareStatement(sql)){
                statement.setInt(1,productId);
               try(ResultSet resultSet= statement.executeQuery()){
                while (resultSet.next()){
                        product=new Product(
                                resultSet.getInt("product_id"),
                                resultSet.getString("name"),
                                resultSet.getInt("stock_count"));
                   }
               }
            } catch (SQLException e) {
                throw new DataAccessException("Veritabanında hata olustu",e);
            }

            return product;
        }


        public void updateStockCount(int productId,double newStockCount) {
            String sql="update products set stock_count=? where product_id=? ";
            try(Connection connection= dbHelper.getConnection();
                PreparedStatement statement= connection.prepareStatement(sql)){
                statement.setDouble(1, newStockCount);
                statement.setInt(2, productId);
                statement.executeUpdate();

            } catch (SQLException e) {
                throw new DataAccessException("Veritabanında hata olustu",e);
            }
        }
        @Override
        public void delete(Product product) {

        }

        @Override
        public void update(Product entity) {

        }




        @Override
        public List<Product> getAll() {
            return List.of();
        }


    }
