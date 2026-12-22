package com.sms.service;

import java.util.List;

import com.sms.dao.StudentDAO;
import com.sms.dao.impl.StudentDAOImpl;
import com.sms.model.Student;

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
		
		
		if(student.getName()==null || student.getName().trim().isEmpty()) {
			
			throw new IllegalArgumentException("Name cannot be empty");
		}
		
		
		if(student.getAge() < 18) {
			
			throw new IllegalArgumentException("Student age must be atleast 18");
		}
	}
	
	
	
	
	
	
	
	public List<Student> searchStudents(String keyword) {
		
		if(keyword == null || keyword.trim().isEmpty()) {
			return studentDAO.getAllStudents();
		}
		
		return studentDAO.searchStudents(keyword.trim());
	}
	

}
