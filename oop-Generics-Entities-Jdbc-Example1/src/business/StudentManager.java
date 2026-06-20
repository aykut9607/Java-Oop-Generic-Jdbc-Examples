package business;

import core.utilities.DataAccessException;
import dataAccess.IStudentDao;
import entities.Student;
import java.sql.SQLException;
import java.util.List;

public class StudentManager implements IStudentService{

    private IStudentDao studentDao;
    public StudentManager(IStudentDao studentDao) {
        this.studentDao = studentDao;
    }

    @Override
    public void registerStudent(Student student) {
            if (student.getGpa() < 0) {
                System.out.println("not 0 dan kucuk olamaz :"+student.getGpa());
            } else {
                studentDao.add(student); // Bu metot SQLException fırlatıyor
                System.out.println("öğrenci ekleme basarılı");
            }
    }

    public void deleteStudent(Student student)  {
        studentDao.delete(student);
        System.out.println("Öğrenci silme basarılı");
    }

    @Override
    public List<Student> getAllStudents()  {
            return studentDao.getAll();
    }

    public void listAll()   {//bu stream ile  listeleme
        getAllStudents().stream().forEach(student->{
            System.out.println(student.getId()+" "+student.getFirstName()+" "+student.getLastName()+" "+student.getGpa());
        });
        //normal listeleme yukardakiyle aynı
//        for(Student student:getAllStudents()){
//            System.out.println(student.getId()+" "+student.getFirstName()+" "+student.getLastName()+" "+student.getGpa());
//          }
    }
}
