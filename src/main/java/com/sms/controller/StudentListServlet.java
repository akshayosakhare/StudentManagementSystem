package com.sms.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sms.model.Student;
import com.sms.service.StudentService;


@WebServlet("/students")
public class StudentListServlet extends HttpServlet {
	
	
	private StudentService studentService = new StudentService();
	
	
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		List<Student> students = studentService.getAllStudents();
		
		
//		System.out.println(students);
//		System.out.println(students.size());
		
		
		request.setAttribute("students", students);
		
		
		
		
		
		
//		System.out.println(request.getAttribute("students"));
//		
//		
//		jdbc debugging
//		System.out.println("StudentListServlet executed");
		
		
		
		request.getRequestDispatcher("/WEB-INF/views/students/list.jsp").forward(request, response);
		
		
		
		
		
	}

}
