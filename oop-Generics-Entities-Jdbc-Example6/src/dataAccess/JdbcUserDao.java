package dataAccess;

import core.utilities.DataAccessException;
import core.utilities.db.DbHelper;
import entities.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class JdbcUserDao implements IUserDao{

    DbHelper dbHelper;
    public JdbcUserDao(DbHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    @Override
    public void add(User user) {
        String sql="insert into users(name,total_debt,monthly_income,financial_iq_score) values(?,?,?,?)";
        try(Connection connection= dbHelper.getConnection();
            PreparedStatement statement= connection.prepareStatement(sql)){
            statement.setString(1, user.getName());
            statement.setDouble(2,user.getTotalDebt());
            statement.setDouble(3,user.getMonthlyIncome());
            statement.setInt(4,user.getFinancialIqScore());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("veritabanında hata olustu",e);
        }
    }

    @Override
    public void delete(User user) {

    }

    @Override
    public void update(User user) {

    }

    @Override
    public List<User> getAll() {
        return List.of();
    }
}
