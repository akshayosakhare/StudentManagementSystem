package com.sms.dao;

import java.util.List;

import com.sms.model.Student;

public interface StudentDAO {
	
	
	boolean insertStudent(Student student);
	
	
	List<Student> getAllStudents();
	
	Student getStudentById(int id);
	
	
	boolean updateStudent(Student student);
	
	
	
	boolean deleteStudent(int id);
	
	
	
	List<Student> searchStudents(String keyword);

}
