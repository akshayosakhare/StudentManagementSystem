package com.sms.validation;

import java.util.regex.Pattern;

import com.sms.model.Student;

public class StudentValidator {
	
	
	
	private static final Pattern EMAIL_PATTERN = 
			Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
	
	
	
	
	private StudentValidator() {
		
	}
	
	
	
		public static ValidationResult validate (Student student) {
			
			ValidationResult result = new ValidationResult();
			
			
			if(student == null) {
				
				result.addError("Student information is required");
				
				return result;
			}
			
			
			validateRollNumber(student.getRollNumber(), result);
			validateName(student.getName(), result);
			validateEmail(student.getEmail(), result);
			validateCourse(student.getCourse(), result);
			validateAge(student.getAge(), result);
			
			return result;
		}
		
		
		
		
		
		
		
		private static void validateRollNumber(String rollNumber, ValidationResult result) {
			
			
			
			
			if(rollNumber == null ||
					rollNumber.trim().isEmpty()) {
				
				
				
				result.addError("Roll Number is required");
				
				
			} else if (rollNumber.trim().length() > 20) {
				
				
				result.addError("Roll Number cannot exceed 20 characters");
			}
		}
		
		
		
		
		
		
		private static void validateName(String name, ValidationResult result) {
			
			
			if(name == null ||
					name.trim().isEmpty()) {
				
				
				result.addError("Name is required");
			
			
			} else if(name.trim().length() < 2 ||
					name.trim().length() > 100) {
				
				
				
				
				
				result.addError("Name must contaion 2 to 100 characters");
				
			} else if(!name.trim().matches("^[\\p{L}][\\p{L} '-]*$")) {
				
				result.addError("name contains invalid characters");
				
			}
		}
		
		
		
		
		
		
		private static void validateEmail(String email, ValidationResult result) {
			
			
			if(email == null ||
					email.trim().isEmpty()) {
				
				result.addError("Email is required");
				
			
			
			
			} else if (email.trim().length() > 254) {
				
				
				result.addError("Email can't exceed 254 characters");
			
			
			
			} else if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
				
				
				result.addError("Invalid email format");
			}
		}
		
		
		
		
		
		
		private static void validateCourse(String course, ValidationResult result) {
			
			
			if(course == null ||
					course.trim().isEmpty()) {
				
				
			result.addError("Course is required");
			
			
		} else if(course.trim().length() < 2 ||
					course.trim().length() > 100) {
			
			
			
			result.addError("Course must contaion 2 to 100 characters");
			
		}
		
		
		
	}
		
		
		
		
		
		
		
		private static void validateAge(int age, ValidationResult result) {
			
			
			
			if(age < 15 || age > 100) {
				
				
				result.addError("Age must be between 15 and 100");
			}
		}

}
