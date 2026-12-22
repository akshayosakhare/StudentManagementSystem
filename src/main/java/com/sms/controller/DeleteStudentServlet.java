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
	
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
		
		
		String idParameter = request.getParameter("id");
		
		
		int id;
		
		
		try {
			
			
			id = Integer.parseInt(idParameter);
			
			
		} catch (NumberFormatException e) {
			
			
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid Student Id");
			
			return;
			
		}
		
		
		
		
		
		if(id <= 0) {
			
			response.sendError(HttpServletResponse.SC_BAD_REQUEST,"Invlaid Student Id");
			
			return;
		}
		
		
		boolean deleted = studentService.deleteStudent(id);
		
		
		
		if(!deleted) {
			
			
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Student not found");
			
			return;
			
		}
		
		
		
		
		
		
		response.sendRedirect(request.getContextPath()+ "/students");
		
	}

}
