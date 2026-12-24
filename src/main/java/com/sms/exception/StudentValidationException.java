package com.sms.exception;

import java.util.List;

public class StudentValidationException extends RuntimeException{
	
	
	private static final long serialVerisonUID = 1L;
	
	
	private static List<String> errors;
	
	
	
	public StudentValidationException(List<String> errors) {
		
		super("Student Validation Failed");
		
		
		
		this.errors = List.copyOf(errors);
		
	}
	
	public List<String> getErrors() {
		return errors;
	}

}
