package dataAccess;

import core.utilities.DataAccessException;
import core.utilities.DbHelper;
import entities.Student;
import entities.Teacher;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcTeacherDao implements ITeacherDao{

    private DbHelper dbHelper;
    public JdbcTeacherDao(DbHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

/* Hata oluşursa alttaki close'lar çalışmaz!
connection = dbHelper.getConnection();
statement = connection.prepareStatement(sql);
statement.executeUpdate();
statement.close();
connection.close();*/


    /*@Override aslında fonksyionlar boyle olmalı try/catch yapısı için
public void delete(Student student) throws SQLException {
    String sql = "delete from students where id = ?";

    // Parantez içinde açılan kaynaklar, blok bitince otomatik kapanır.
    try (Connection connection = dbHelper.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, student.getId());
        statement.executeUpdate();

    } // Burada Java otomatik olarak: statement.close() ve connection.close() yapar.
}*/


    @Override
    public void add(Teacher teacher) {
        try {
            Connection connection = null;
            PreparedStatement statement = null;
            ResultSet resultSet;
            connection = dbHelper.getConnection();
            String sql = "insert into school.teachers (id,first_name,last_name,salary) values(?,?,?,?) ";
            statement = connection.prepareStatement(sql);
            statement.setInt(1, teacher.getId());
            statement.setString(2, teacher.getFirstName());
            statement.setString(3, teacher.getLastName());
            statement.setDouble(4, teacher.getSalary());
            statement.executeUpdate();
            statement.close();
            connection.close();
        }
        catch (SQLException e){
            throw new DataAccessException("veritabanında  sorun yasandı",e);
        }
    }

    @Override
    public void update(Teacher entity) {

    }

    @Override
    public void delete(Teacher teacher) {
        String sql = "delete from school.teachers where id=? ";

        try (Connection  connection = dbHelper.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setInt(1, teacher.getId());
            statement.executeUpdate();
            // statement.close();gerek yok bunlara try with resources kullandık(wrapper) yani kendi gizli finally si var
            //connection.close(); ve o finally de bu kodları calıstırır.
        }
        catch (SQLException e){
            throw new DataAccessException("veritabanında  sorun yasandı",e);
        }
    }

    @Override
    public List<Teacher> getAll() {
      try {
            Connection connection = null;
            Statement statement = null;
            ResultSet resultSet;
            connection = dbHelper.getConnection();
            statement = connection.createStatement();
            String sql = "select * from school.teachers ";
            resultSet = statement.executeQuery(sql);
            List<Teacher> teachers = new ArrayList<Teacher>();
            while (resultSet.next()) {
                teachers.add(new Teacher(resultSet.getInt("id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getDouble("salary")));
            }
            statement.close();
            connection.close();
            return teachers;
           }
        catch (SQLException e){
            throw new DataAccessException("veritabanında  sorun yasandı",e);
        }
    }
}
