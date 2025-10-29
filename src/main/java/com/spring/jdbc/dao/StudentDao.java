package com.spring.jdbc.dao;

import java.util.List;

import com.spring.jdbc.entities.Student;

public interface StudentDao {
	int insert(Student student);
    int update(Student student);
    int delete(int studentId);
    Student getStudent(int studentId);
    List<Student> getAllStudents();

}


/*this interface defines a contract (a set of abstract methods) for all operations related to the Student entity 
— such as adding, updating, deleting, or fetching students from a database.
*/


/*
🧩 In Short

1.StudentDao interface = blueprint for student database operations
2.StudentDaoImpl class = actual database interaction logic.

*/