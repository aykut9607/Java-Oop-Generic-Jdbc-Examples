package dataAccess;

import core.utilities.DataAccessException;
import core.utilities.DbHelper;
import entities.Cargo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcCargoDao implements ICargoDao{

    private DbHelper dbHelper;

    public JdbcCargoDao(DbHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    @Override
    public void add(Cargo cargo) {
        String sql="insert into cargos (tracking_number,success) values (?,?)";
        try(Connection connection=dbHelper.getConnection();
        PreparedStatement statement=connection.prepareStatement(sql)){
        statement.setString(1, cargo.getTrackingNumber());
        statement.setBoolean(2,cargo.isStatus());
        statement.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Veritabanında hata olustu");
        }
    }

    @Override
    public void delete(Cargo cargo) {

    }

    @Override
    public void update(Cargo cargo) {

    }

    @Override
    public List<Cargo> allCargo() {
        String sql="select * from cargos";
        List<Cargo>cargos=new ArrayList<>();
        try(Connection connection=dbHelper.getConnection();
            Statement statement= connection.createStatement()){
            try(ResultSet resultSet= statement.executeQuery(sql)){
                while (resultSet.next()){
                    cargos.add(new Cargo(resultSet.getInt("id"),
                            resultSet.getString("tracking_number"),
                            resultSet.getBoolean("success")));
                }
            }

        } catch (SQLException e) {
            throw new DataAccessException("Veritabanında hata oluştu");
        }

        return List.of();
    }
}
