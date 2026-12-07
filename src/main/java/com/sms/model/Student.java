package com.sms.model;

public class Student {
	
	private int id;
	private String rollNumber;
	private String name;
	private String email;
	private String course;
	private int age;
	
	
	
	
	public Student() {
		
	}
	
	
	
	public Student(int id,
					String rollNumber,
					String name,
					String email,
					String course,
					int age) {
		this.id = id;
		this.rollNumber = rollNumber;
		this.name = name;
		this.email = email;
		this.course = course;
		this.age = age;
	}
	
	
	
	
	
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	
	public String getRollNumber() {
		return rollNumber;
	}
	
	public void setRollNumber(String rollNumber) {
		this.rollNumber = rollNumber;
	}
	
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	public String getCourse() {
		return course;
	}
	
	public void setCourse(String course) {
		this.course = course;
	}
	
	
	public int getAge() {
		return age;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	
	
	
	@Override
	public String toString() {
		return "Student [id = " + id
				+ ", rollNumber = " + rollNumber
				+ ", name = " + name
				+ ", email = "+ email
				+ ", course = "+ course
				+ ", age = "+ age + "]";
	}
	
	

}
