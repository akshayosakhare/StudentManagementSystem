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
		
		
		String keyword = request.getParameter("search");
		
		
		if(keyword != null) {
			
			keyword = keyword.trim();
			
			System.out.println("search keyword length: "+ keyword.length());
			
			if(keyword.length() > 100) {
				
				response.sendError(HttpServletResponse.SC_BAD_REQUEST, "search keyword is too long");
			return;
			}
			
		}
		
		
		
		List<Student> students;
		
		
		if(keyword == null || keyword.trim().isEmpty()) {
			
			
			students = studentService.getAllStudents();
			
			
		} else {
			
			students = studentService.searchStudents(keyword);
			
		}
		
		
//		System.out.println(students);
//		System.out.println(students.size());
		
		
		request.setAttribute("students", students);
		
		
		
		request.setAttribute("searchKeyword", keyword == null? "" : keyword);
		
		
//		System.out.println(request.getAttribute("students"));
//		
//		
//		jdbc debugging
//		System.out.println("StudentListServlet executed");
		
		
		
		request.getRequestDispatcher("/WEB-INF/views/students/list.jsp").forward(request, response);
		
		
		
		
		
	}

}
