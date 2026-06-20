package dataAccess;
import core.utilities.DataAccessException;
import entities.Student;
import core.utilities.DbHelper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcStudentDao implements IStudentDao{

    private DbHelper dbHelper;
    public JdbcStudentDao(DbHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    @Override
    public void add(Student student){
        try {
            Connection connection = null;
            PreparedStatement statement = null;
            ResultSet resultSet;
            connection = dbHelper.getConnection();
            String sql = "insert into school.students (id,first_name,last_name,gpa) values(?,?,?,?) ";
            statement = connection.prepareStatement(sql);
            statement.setInt(1, student.getId());
            statement.setString(2, student.getFirstName());
            statement.setString(3, student.getLastName());
            statement.setDouble(4, student.getGpa());
            statement.executeUpdate();
            statement.close();
            connection.close();
        }
        catch (SQLException e){
            throw new DataAccessException("veritabanında  sorun yasandı",e);
        }
    }

    @Override
    public void update(Student student) {

    }

    @Override
    public void delete(Student student)  {//TRY with resources:wrapping-acıklaması altta.Kurumsal yol budur.
        //dataaccess de hatayı yakala ve manager ugrasmasın.hata TRY with resources ile yapılır.
        //throws zaten olamaz cunku IEntityRepository interface metotları da değişir bu daolmaz çıplak kalmalılar
        //bu yontemde java kendisi kapatır statement ve connecitonu kullanıcıya bırakmaz yani ondan daha yaygındır

        String sql = "delete from school.students where id=? ";
        try (Connection connection = dbHelper.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setInt(1, student.getId());
            statement.executeUpdate();
        }

    catch (SQLException e){
            throw new DataAccessException("veritabanında  sorun yasandı",e);
        }
        //burda gizli finally var statement.close(); ve connection.close(); kodlarını calıstırıyor arka planda
    }

    //TRY with Resources :
//    public void delete(Student student) throws SQLException {
//
//        String sql = "delete from school.students where id=? ";
//        try (Connection connection = dbHelper.getConnection();//1.kaynak ; ile ayırdık
//             PreparedStatement statement = connection.prepareStatement(sql)) {//2.kaynak.parantezi kapatıp suslu parantezi acınca operasyon alanını acmıs oluyoruz
//            //hata olursa da throw hallediyor.
//             statement.setInt(1, student.getId());
//             statement.executeUpdate();
//        }//burda bittiği an finally bolgu otomatik olarak ilk olarak statement sonra da baglantıyı kapatıyor(stack mantıgı ile)
//
//        /*catch (SQLException e){
//            throw new DataAccessException("veritabanında  sorun yasandı",e);
//        }*/
//    }

    @Override
    public List<Student> getAll()  {
        try {
            Connection connection = null;
            Statement statement = null;
            ResultSet resultSet;
            connection = dbHelper.getConnection();
            statement = connection.createStatement();
            String sql = "select * from school.students ";
            resultSet = statement.executeQuery(sql);
            List<Student> students = new ArrayList<Student>();
            while (resultSet.next()) {
                students.add(new Student(resultSet.getInt("id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getDouble("gpa")));
            }
            statement.close();
            connection.close();
            return students;
        }

        catch (SQLException e){
            throw new DataAccessException("veritabanında  sorun yasandı",e);
        }
    }
    /*public List<Student> getAll() {
    String sql = "select * from students";
    List<Student> students = new ArrayList<>();

    // ÜÇ TANE KAYNAĞI AYNI ANDA YÖNETİYORUZ
    try (Connection connection = dbHelper.getConnection();
         Statement statement = connection.createStatement();
         ResultSet resultSet = statement.executeQuery(sql)) { // <--- Üçü de parantez içinde!

        while (resultSet.next()) {
            students.add(new Student(...));
        }
        return students;

    } catch (SQLException e) {
        throw new DataAccessException("Listeleme hatası", e);
    }
    // Java burada resultSet, statement ve connection'ı SIRAYLA kapatır.
}*/
}
