package com.sms.test;

import java.util.List;

import com.sms.dao.StudentDAO;
import com.sms.dao.impl.StudentDAOImpl;
import com.sms.model.Student;

public class StudentSearchTest {
	
	
	public static void main(String[] args) {
		
		StudentDAO dao = new StudentDAOImpl();
		
		List<Student> results = dao.searchStudents("exy");
		
		
		for(Student student : results) {
			
			System.out.println(student.getId()+" "+student.getName()+" "+student.getRollNumber());
		}
	}

}
