package com.sms.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sms.service.StudentService;

@WebServlet("/delete-student")
public class DeleteStudentServlet extends HttpServlet{
	
	
	private StudentService studentService = new StudentService();
	
	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		
		
		int id = Integer.parseInt(request.getParameter("id"));
		
		
		studentService.deleteStudent(id);
		
		
		response.sendRedirect(request.getContextPath()+ "/students");
		
	}

}
