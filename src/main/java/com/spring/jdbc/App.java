package com.spring.jdbc;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import com.spring.jdbc.dao.StudentDao;
import com.spring.jdbc.entities.Student;

public class App 
{
    public static void main( String[] args )
    {   
     System.out.println("Program Started...");

       // 1️⃣ Load the Spring configuration file
       ApplicationContext context = new ClassPathXmlApplicationContext("com/spring/jdbc/config.xml");
    // ApplicationContext context = new AnnotationConfigApplicationContext(JdbcConfig.class);

       // 2️⃣ Get the StudentDao bean
       StudentDao studentDao = context.getBean("studentDao", StudentDao.class);

       // 3️⃣ Create a new student object
       Student student = new Student();
       student.setId(111);
       student.setName("bhumi");
       student.setCity("Birgunj");

       // 4️⃣ Insert operation
       int result = studentDao.insert(student);
       System.out.println("Student added: " + result);

       // 5️⃣ Update operation
       student.setName("bhumi Kumari");
       student.setCity("Birgunj");
       int updateResult = studentDao.update(student);
       System.out.println("Student updated: " + updateResult);

       // 6️⃣ Fetch single student
       Student s = studentDao.getStudent(111);
       System.out.println("Fetched Student: " + s);

       // 7️⃣ Fetch all students
       List<Student> allStudents = studentDao.getAllStudents();
       for (Student st : allStudents) {
           System.out.println(st);
       }

      //  8️⃣ Delete operation
     //  int deleteResult = studentDao.delete(111);
      // System.out.println("Student deleted: " + deleteResult);

       System.out.println("Program Ended...");
   
    
     }
}
