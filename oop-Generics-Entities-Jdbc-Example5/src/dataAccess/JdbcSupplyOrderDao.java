package dataAccess;

import core.utilities.DataAccessException;
import core.utilities.db.DbHelper;
import entities.SupplyOrder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class JdbcSupplyOrderDao implements ISupplyOrderDao {

    private DbHelper dbHelper;

    public JdbcSupplyOrderDao(DbHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    @Override
    public void add(SupplyOrder order) {
         String sql="insert into orders (buyer_id,supplier_id,amount) values(?,?,?)";

        try(Connection connection= dbHelper.getConnection();
            PreparedStatement statement= connection.prepareStatement(sql)){
            statement.setInt(1, order.getBuyerId());
            statement.setInt(2, order.getSupplierId());
            statement.setDouble(3, order.getAmount());
            statement.executeUpdate();

       } catch (SQLException e) {
            throw new DataAccessException("Veritabanında hata olustu");
        }
    }

    @Override
    public void delete(SupplyOrder order) {

    }

    @Override
    public void update(SupplyOrder order) {

    }

    @Override
    public List<SupplyOrder> getAll() {
        return List.of();
    }
}
