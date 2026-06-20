package business;

import entities.Teacher;
import java.sql.SQLException;
import java.util.List;

public interface ITeacherService {

    void registerTeacher(Teacher teacher);
    void deleteTeacher(Teacher teacher);
    List<Teacher> getAllTeachers();//birden fazla ogrenci içeren ogrenci Listesi return ediyor
     void listAll();
}
