package com.learn.jdbc.dao;
import java.sql.SQLException;
import java.util.List;
import com.learn.jdbc.model.Student;

// defined the operations that can be performes on students table
// contract : menu of options ur database supports
public interface StudentDao {
    List<Student> getAllStudents() throws SQLException; // used to get all students and it will also throw the exception sql exec
   void addStudent(Student student) throws SQLException;
    void updateStudent(Student student) throws SQLException; // used to update student
    void deleteStudent(int id) throws SQLException; // used to delete student
}
