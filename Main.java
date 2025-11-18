package com.learn.jdbc;

import java.sql.SQLException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import com.learn.jdbc.dao.StudentDAOImpl;
import com.learn.jdbc.model.Student;
import com.learn.jdbc.service.StudentService;



import java.util.List;

public class Main {

    private static final String URL = "jdbc:mysql://localhost:3386/demo_batch?useSSL=false&serverTimezone=UTC&rewriteBatchedStatements=true";
    private static final String DBUSER = "root";
    private static final String DBPASSWORD = "12345";

    public static void main(String[] args) {

        // Create service object
        StudentService service = new StudentService();
//
//        service.addStudent(new Student(1, "John", "20", "A"));
//        service.addStudent(new Student(2, "Nandhini", "22", "B"));
//        service.addStudent(new Student(3, "Roshan", "21", "A+"));
//        service.addStudent(new Student(4, "Devangam", "23", "B+"));
//        service.addStudent(new Student(5, "Abhay", "19", "A"));

        // update

        Student updateStudent = new Student(3, "Roshan", "21", "A++");
        service.updateStudent(updateStudent);

        // delete

        service.deleteStudent(2);  // correct



        // Display all student

        List<Student> students = service.getAllStudents();
        students.forEach(System.out::println);

    }
}
