package com.sms.exception;

public class DuplicateStudentException extends RuntimeException{
	
	
	private static final long serialVersionUID = 1L;
	
	
	public DuplicateStudentException() {
		
		super("a student with this roll number already exists");
	}

}
