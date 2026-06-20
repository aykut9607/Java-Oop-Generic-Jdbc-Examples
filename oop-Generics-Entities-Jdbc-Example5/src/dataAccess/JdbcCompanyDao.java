package dataAccess;

import core.utilities.DataAccessException;
import core.utilities.db.DbHelper;
import entities.BaseCompany;
import entities.TechCompany;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcCompanyDao implements ICompanyDao {

    private DbHelper dbHelper;

    public JdbcCompanyDao(DbHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    @Override
    public void updateBalance(int companyId, double newBalance) {
        String sql="update companies set balance=? where id=? ";
        try(Connection connection= dbHelper.getConnection();
            PreparedStatement statement= connection.prepareStatement(sql)){
            statement.setDouble(1, newBalance);
            statement.setInt(2, companyId);
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new DataAccessException("Veritabanında hata olustu");
        }
    }

    @Override
    public BaseCompany getById(int companyId) {//id ye gore bir Base company doncek yani tech company.
        //biz de company deki balance ı kullancaz .
        BaseCompany company=null;
        String sql="select * from companies where id=?";
        try(Connection connection= dbHelper.getConnection();
            PreparedStatement statement= connection.prepareStatement(sql)){
            statement.setInt(1,companyId);
            try(ResultSet resultSet= statement.executeQuery()){
                while (resultSet.next()){
                    company=new TechCompany(
                            resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getDouble("balance"));

                }
            }

        } catch (SQLException e) {
            throw new DataAccessException("veritabanında hata olustu");
        }
        return company;
    }

    @Override
    public void add(BaseCompany company) {
        String sql="insert into companies (name,balance) values(?,?)";
        try(Connection connection= dbHelper.getConnection();
            PreparedStatement statement= connection.prepareStatement(sql)){
            statement.setString(1, company.getName());
            statement.setDouble(2, company.getBalance());
            statement.executeUpdate();

       } catch (SQLException e) {
            throw new DataAccessException("Veritabanında hata olustu");
        }
    }

    @Override
    public void delete(BaseCompany company) {

    }

    @Override
    public void update(BaseCompany company) {

    }

    @Override
    public List<BaseCompany> getAll() {
        return List.of();
    }

}