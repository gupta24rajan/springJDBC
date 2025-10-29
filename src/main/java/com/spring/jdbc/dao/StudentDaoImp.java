package com.spring.jdbc.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

import com.spring.jdbc.entities.Student;
import com.spring.jdbc.rowmapper.RowMapperImpl;

public class StudentDaoImp implements StudentDao{

	public JdbcTemplate jdbcTemplate;
	
	// Setter for dependency injection
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	@Override
    public int insert(Student student) {
        String query = "INSERT INTO student(id, name, city) VALUES(?, ?, ?)";
        return jdbcTemplate.update(query, student.getId(), student.getName(), student.getCity());
    }

    @Override
    public int update(Student student) {
        String query = "UPDATE student SET name=?, city=? WHERE id=?";
        return jdbcTemplate.update(query, student.getName(), student.getCity(), student.getId());
    }

    @Override
    public int delete(int studentId) {
        String query = "DELETE FROM student WHERE id=?";
        return jdbcTemplate.update(query, studentId);
    }

    @Override
    public Student getStudent(int studentId) {
        String query = "SELECT * FROM student WHERE id=?";
        return jdbcTemplate.queryForObject(query, new RowMapperImpl(), studentId);
    }

    @Override
    public List<Student> getAllStudents() {
        String query = "SELECT * FROM student";
        return jdbcTemplate.query(query, new RowMapperImpl());
    }

}
