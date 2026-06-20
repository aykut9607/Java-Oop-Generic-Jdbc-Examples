package business;

import entities.Student;
import java.util.List;

public interface IStudentService {
    void registerStudent(Student student);
    void deleteStudent(Student student) ;
    List<Student> getAllStudents();//birden fazla ogrenci içeren ogrenci Listesi return ediyor
     void listAll() ;
}

