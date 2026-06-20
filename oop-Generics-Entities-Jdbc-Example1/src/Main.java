import business.IStudentService;
import business.ITeacherService;
import business.StudentManager;
import business.TeacherManager;
import dataAccess.*;
import entities.Student;
import core.utilities.DbHelper;
import entities.Teacher;

import java.io.IOException;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws IOException, SQLException {

        IStudentDao dao=new JdbcStudentDao(new DbHelper());
        IStudentService studentService=new StudentManager(dao);
        //studentService.registerStudent(new Student(10,"kimballll","chooo",3));
//        studentService.registerStudent(new Student(2,"patrick","jane",3.5));
//        studentService.registerStudent(new Student(3,"mike","conley",2));
//        studentService.registerStudent(new Student(4,"kurt","ahmet",4));
//        studentService.registerStudent(new Student(5,"kaan","kural",-1));//hata vercek
//
//        Student student6=new Student(6,"silinecek","eleman",2);
//        studentService.registerStudent(student6);
//
       studentService.listAll();
//
//        System.out.println("-----------");
//        studentService.deleteStudent(student6);
//
//        studentService.listAll();
//        System.out.println("-----------");

        //ITeacherDao dao1=new JdbcTeacherDao(new DbHelper());
        //ITeacherService teacherService=new TeacherManager(dao1);
        //teacherService.registerTeacher(new Teacher(10,"chooo","kimballll",4));
//        teacherService.registerTeacher(new Teacher(2,"patrick","jane",3.5));
//        teacherService.registerTeacher(new Teacher(3,"mike","conley",2));
//        teacherService.registerTeacher(new Teacher(4,"kurt","ahmet",4));
//        teacherService.registerTeacher(new Teacher(5,"kaan","kural",-1));//hata vercek
//
//        Teacher teacher6=new Teacher(6,"silinecek","öğretmen",1000);
//        teacherService.listAll();
//        System.out.println("-----------");
//
//        teacherService.deleteTeacher(teacher6);
//        teacherService.listAll();
//
//        System.out.println("---------");

//        IStudentDao dao3=new HibernateStudentDao(new DbHelper());
//        IStudentService studentService1=new StudentManager(dao3);
//        studentService1.registerStudent(new Student(4,"kurt","ahmet",4));
//
//        System.out.println("--------------");
//
//        ITeacherDao dao4=new HibernateTeacherDao(new DbHelper());
//        ITeacherService teacherService1=new TeacherManager(dao4);
//        teacherService1.registerTeacher(new Teacher(4,"kurt","ahmet",4));


    }
}