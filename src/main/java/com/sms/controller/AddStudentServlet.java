package com.sms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sms.exception.DuplicateStudentException;
import com.sms.exception.StudentValidationException;
import com.sms.model.Student;
import com.sms.service.StudentService;
import com.sms.util.HtmlUtil;

@WebServlet("/add-student")
public class AddStudentServlet extends HttpServlet {
	
	private StudentService studentService = new StudentService();
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		
		request.setCharacterEncoding("UTF-8");
		
		String rollNumber = request.getParameter("rollNumber");
		
		String name = request.getParameter("name");
		
		String email = request.getParameter("email");
		
		String course = request.getParameter("course");
		
		String ageParameter = request.getParameter("age");
		
		int age;
		
		
		
		try {
			
			
			age = Integer.parseInt(ageParameter);
			
		} catch(NumberFormatException e) {
			
			request.setAttribute("errors", java.util.List.of("age must be a valid whole number"));
			
			
			
			preserveFormValues(
					request,
					rollNumber,
					name,
					email,
					course,
					ageParameter);
			
			
			request.getRequestDispatcher("WEB-INF/views/students/add.jsp").forward(request, response);
			
			return;
		}
		
		
		
		
		
		
		Student student = new Student();
		
		
		
		student.setRollNumber(rollNumber);
		
		student.setName(name);
		
		student.setEmail(email);
		
		student.setCourse(course);
		
		student.setAge(age);
		
		
		
		
		try {
			
			
			boolean added = studentService.addStudent(student);
			
			
			if(added) {
				
				response.sendRedirect(request.getContextPath() + "/students");
			} else {
				
				
				request.setAttribute("errors", java.util.List.of("unable to add student"));
				
				
				
				preserveFormValues(
						request,
						rollNumber,
						name,
						email,
						course,
						ageParameter);
				
				
				
				response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
				
				
				
				request.getRequestDispatcher("WEB-INF/views/students/add.jsp").forward(request, response);
			}
			
		} catch (StudentValidationException e) {
			
			
			request.setAttribute("errors", e.getErrors());
			
			
			
			preserveFormValues(
					request,
					rollNumber,
					name,
					email,
					course,
					ageParameter);
			
			
			response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
			
			
			request.getRequestDispatcher("WEB-INF/views/students/add.jsp").forward(request, response);
			
		} catch(DuplicateStudentException e) {
			
			request.setAttribute("errors", java.util.List.of(e.getMessage()));
			
			
			preserveFormValues(
					request,
					rollNumber,
					name,
					email,
					course,
					ageParameter);
			
			
			response.setStatus(HttpServletResponse.SC_CONFLICT);
			
			
			request.getRequestDispatcher("WEB-INF/views/students/add.jsp").forward(request, response);
		}
		
		
		
		
	}
	
	
	
	
	
	
	private void preserveFormValues(
			HttpServletRequest request,
			String rollNumber,
			String name,
			String email,
			String course,
			String age) {
		
		
		request.setAttribute("formRollNumber", HtmlUtil.escapeHtml(rollNumber));
		
		request.setAttribute("formName", HtmlUtil.escapeHtml(name));
		
		request.setAttribute("formEmail", HtmlUtil.escapeHtml(email));
		
		request.setAttribute("formCourse", HtmlUtil.escapeHtml(course));
		
		request.setAttribute("formAge", HtmlUtil.escapeHtml(age));
	}
	
	
	
	

}






