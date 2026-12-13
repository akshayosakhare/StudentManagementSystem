package com.sms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sms.model.Student;
import com.sms.service.StudentService;

@WebServlet("/edit-student")
public class EditStudentServlet extends HttpServlet{
	
	private StudentService studentService = new StudentService();
	
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		int id = Integer.parseInt(request.getParameter("id"));
		
		
		Student student = studentService.getStudentById(id);
		
		
		
		request.setAttribute("student", student);
		
		
		
		request.getRequestDispatcher("/students/edit.jsp").forward(request, response);
		
		
	}

}
