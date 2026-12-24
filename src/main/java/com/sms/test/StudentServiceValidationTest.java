package com.sms.test;

import com.sms.exception.StudentValidationException;
import com.sms.model.Student;
import com.sms.service.StudentService;

public class StudentServiceValidationTest {
	
	
	public static void main(String[] args) {
		
		StudentService service = new StudentService();
		
		Student invalidStudent = new Student();
		
		
		invalidStudent.setRollNumber("");
		invalidStudent.setName("");
		invalidStudent.setEmail("invalid-email");
		invalidStudent.setCourse("");
		invalidStudent.setAge(-5);
		
		
		
		
		try {
			
			service.addStudent(invalidStudent);
			
			System.out.println("test failed, invalid student was accepted");
		
		
		} catch (StudentValidationException e) {
			
			
			System.out.println("test passed, invalid student was rejected");
			
			System.out.println("validation errors: "+ e.getErrors().size());
			
			
			for(String error : e.getErrors()) {
				
				System.out.println(error);
			}
		}
		
		
		
		
		System.out.println();
		
		try {
			
			
			invalidStudent.setId(-1);
			
			service.updateStudent(invalidStudent);
			
			System.out.println("test failed: invalid update accepted");
		
		
		} catch(StudentValidationException e) {
			
			System.out.println("test passed: invalid update rejected");
			
			System.out.println("errors: "+ e.getErrors());
		}
	}

}
