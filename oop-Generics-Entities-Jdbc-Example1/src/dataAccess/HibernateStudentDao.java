package dataAccess;

import core.utilities.DbHelper;
import entities.Student;
import java.sql.SQLException;
import java.util.List;

public class HibernateStudentDao implements IStudentDao{

    private DbHelper dbHelper;

    public HibernateStudentDao(DbHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    @Override
    public void add(Student student) {

        System.out.println("hibernate ile öğrenci eklendi : "+student.getFirstName());
    }

    @Override
    public void update(Student student) {

    }

    @Override
    public void delete(Student student)  {

    }

    @Override
    public List<Student> getAll() {
        return List.of();
    }
}
