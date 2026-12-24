package com.sms.service;

import java.util.List;

import com.sms.dao.StudentDAO;
import com.sms.dao.impl.StudentDAOImpl;
import com.sms.exception.StudentValidationException;
import com.sms.model.Student;
import com.sms.validation.StudentValidator;
import com.sms.validation.ValidationResult;

public class StudentService {
	
	
	private StudentDAO studentDAO = new StudentDAOImpl();
	
	
	public boolean addStudent(Student student) {
		
		
		validateStudent(student);
		
		return studentDAO.insertStudent(student);
	}
	
	
	
	
	
	
	
	
	public List<Student> getAllStudents() {
		
		return studentDAO.getAllStudents();
	}
	
	
	
	
	
	public Student getStudentById(int id) {
		
		return studentDAO.getStudentById(id);
	}
	
	
	
	
	
	
	public boolean updateStudent(Student student) {
		
		
		if(student == null || student.getId() <= 0) {
			
			
			throw new StudentValidationException(java.util.List.of("Invalid Student Id"));
		}
		
		validateStudent(student);
		
		return studentDAO.updateStudent(student);
	}
	
	
	
	
	
	public boolean deleteStudent(int id) {
		
		if(id <= 0) {
			return false;
		}
		
		
		return studentDAO.deleteStudent(id);
	}
	
	
	
	
	
	
	private void validateStudent(Student student) {
		
		
		ValidationResult result = StudentValidator.validate(student);
		
		
		if(!result.isValid()) {
			
			throw new StudentValidationException(result.getErrors());
		}
	}
	
	
	
	
	
	
	
	public List<Student> searchStudents(String keyword) {
		
		if(keyword == null || keyword.trim().isEmpty()) {
			return studentDAO.getAllStudents();
		}
		
		return studentDAO.searchStudents(keyword.trim());
	}
	

}
