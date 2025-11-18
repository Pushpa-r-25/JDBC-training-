package com.learn.jdbc.service;
import com.learn.jdbc.dao.StudentDao;
import com.learn.jdbc.model.Student;
import com.learn.jdbc.dao.StudentDAOImpl;

import java.sql.SQLException;
import java.util.List;

public class StudentService {
    private final StudentDao studentDao = new StudentDAOImpl();

    public void addStudent(Student student){
        try{
            studentDao.addStudent(student);
            System.out.println("Student added successfully...");
        }
        catch(SQLException e){
            System.out.println(" add encountered an error...");
        }
    }
    public List<Student> getAllStudents(){
        try{
            return studentDao.getAllStudents();
        }
        catch(SQLException e){
            System.out.println("getall encountered an error...");
            return List.of();
        }
    }
    public void updateStudent(Student student){
        try{
            studentDao.updateStudent(student);
            System.out.println("update Student updated successfully...");
        }
        catch(SQLException e){
            System.out.println("update encountered an error...");
        }
    }
    public void deleteStudent(int id){
        try{
studentDao.deleteStudent(id);
System.out.println("Student deleted successfully...");
        }
        catch(SQLException e){
            System.out.println( " delete encountered an error...");
        }
    }
}

