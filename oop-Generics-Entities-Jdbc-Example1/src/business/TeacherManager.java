package business;

import core.utilities.DataAccessException;
import dataAccess.ITeacherDao;
import entities.Teacher;
import java.sql.SQLException;
import java.util.List;

public class TeacherManager implements ITeacherService{
    private ITeacherDao teacherDao;

    public TeacherManager(ITeacherDao teacherDao) {
        this.teacherDao = teacherDao;
    }

    @Override
    public void registerTeacher(Teacher teacher)  {
        if (teacher.getSalary()<0){
            System.out.println("kayıt basarısız.gpa 0 dan küçük olamaz : "+teacher.getSalary());
        }
        else {
            teacherDao.add(teacher);
            System.out.println("Öğretmen ekleme basarılı");
          }
    }

    public void deleteTeacher(Teacher teacher) {
        teacherDao.delete(teacher);
        System.out.println("Öğretmen silme basarılı");
    }

    @Override
    public List<Teacher> getAllTeachers(){
            return teacherDao.getAll();
    }

    public void listAll(){
            for (Teacher teacher : getAllTeachers()) {
                System.out.println(teacher.getId() + " " + teacher.getFirstName() + " " + teacher.getLastName() + " " + teacher.getSalary());
            }
    }
}