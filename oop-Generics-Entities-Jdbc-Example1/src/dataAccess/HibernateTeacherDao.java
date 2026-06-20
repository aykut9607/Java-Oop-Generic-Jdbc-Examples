package dataAccess;

import core.utilities.DbHelper;
import entities.Teacher;
import java.sql.SQLException;
import java.util.List;

public class HibernateTeacherDao implements ITeacherDao{

    private DbHelper dbHelper;

    public HibernateTeacherDao(DbHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    @Override
    public void add(Teacher teacher) {
        System.out.println("hibernate ile oğretmen eklendi. :"+teacher.getFirstName());
    }

    @Override
    public void update(Teacher teacher) {

    }

    @Override
    public void delete(Teacher teacher)  {

    }

    @Override
    public List<Teacher> getAll(){
        return List.of();
    }
}
