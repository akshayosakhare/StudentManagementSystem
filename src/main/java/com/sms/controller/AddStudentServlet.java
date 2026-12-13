package com.sms.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sms.model.Student;
import com.sms.service.StudentService;

@WebServlet("/add-student")
public class AddStudentServlet extends HttpServlet {
	
	private StudentService studentService = new StudentService();
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
		
		String rollNumber = request.getParameter("rollNumber");
		
		String name = request.getParameter("name");
		
		String email = request.getParameter("email");
		
		String course = request.getParameter("course");
		
		int age = Integer.parseInt(request.getParameter("age"));
		
		
		Student student = new Student();
		
		
		
		student.setRollNumber(rollNumber);
		
		student.setName(name);
		
		student.setEmail(email);
		
		student.setCourse(course);
		
		student.setAge(age);
		
		
		
		
		studentService.addStudent(student);
		
		
		
		
		response.sendRedirect(request.getContextPath() + "/students");
		
	}

}
