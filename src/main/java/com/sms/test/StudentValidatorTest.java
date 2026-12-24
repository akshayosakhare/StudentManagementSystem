package com.sms.test;

import com.sms.model.Student;
import com.sms.validation.StudentValidator;
import com.sms.validation.ValidationResult;

public class StudentValidatorTest {
	
	
	public static void main(String[] args) {
		
		
		Student validStudent = new Student();
		
		
		validStudent.setRollNumber("101");
		validStudent.setName("Akshay");
		validStudent.setEmail("akshay@email.com");
		validStudent.setCourse("Java");
		validStudent.setAge(24);
		
		
		
		
		
		ValidationResult validResult = StudentValidator.validate(validStudent);
		
		
		System.out.println("valid student accepted: " + validResult.isValid());
		
		
		
		
		Student invalidStudent = new Student();
		
		invalidStudent.setRollNumber("");
		invalidStudent.setName("");
		invalidStudent.setEmail("invalid-email");
		invalidStudent.setCourse("");
		invalidStudent.setAge(-5);
		
		
		
		ValidationResult invalidResult = StudentValidator.validate(invalidStudent);
		
		
		System.out.println("invalid student rejected: "+ !invalidResult.isValid());
		
		
		System.out.println("Number of validation errors: " + invalidResult.getErrors().size());
		
		
		
		for(String error : invalidResult.getErrors()) {
			System.out.println(error);
		}
		
		
	}

}
