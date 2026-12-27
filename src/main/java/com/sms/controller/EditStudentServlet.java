package com.sms.controller;

import java.io.IOException;
import java.util.List;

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

@WebServlet("/edit-student")
public class EditStudentServlet extends HttpServlet{
	
	private StudentService studentService = new StudentService();
	
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String idParameter = request.getParameter("id");
		
		
		int id;
		
		
		try {
			
			
			id = Integer.parseInt(idParameter);
			
		} catch(NumberFormatException e) {
			
			
			response.sendError(
						HttpServletResponse.SC_BAD_REQUEST, "invalid student id");
			
			return;
		}
		
		
		
		
		
		
		
		Student student = studentService.getStudentById(id);
		
		
		
		if(student == null) {
			
			response.sendError(HttpServletResponse.SC_NOT_FOUND, "student not found");
			
			return;
		}
		
		
		
		request.setAttribute("student", student);
		
		
		
		request.getRequestDispatcher("/WEB-INF/views/students/edit.jsp").forward(request, response);
		
		
	}
	
	
	
	
	
	
	
	@Override
	protected void doPost(
	        HttpServletRequest request,
	        HttpServletResponse response)
	        throws ServletException, IOException {

	    request.setCharacterEncoding("UTF-8");

	    String idParameter = request.getParameter("id");

	    int id;

	    try {

	        id = Integer.parseInt(idParameter);

	    } catch (NumberFormatException e) {

	        response.sendError(
	                HttpServletResponse.SC_BAD_REQUEST,
	                "Invalid student ID."
	        );

	        return;
	    }

	    if (id <= 0) {

	        response.sendError(
	                HttpServletResponse.SC_BAD_REQUEST,
	                "Invalid student ID."
	        );

	        return;
	    }

	    Student existingStudent =
	            studentService.getStudentById(id);

	    if (existingStudent == null) {

	        response.sendError(
	                HttpServletResponse.SC_NOT_FOUND,
	                "Student not found."
	        );

	        return;
	    }

	    String rollNumber =
	            request.getParameter("rollNumber");

	    String name =
	            request.getParameter("name");

	    String email =
	            request.getParameter("email");

	    String course =
	            request.getParameter("course");

	    String ageParameter =
	            request.getParameter("age");

	    int age;

	    try {

	        age = Integer.parseInt(ageParameter);

	    } catch (NumberFormatException e) {

	        request.setAttribute(
	                "errors",
	                List.of("Age must be a valid whole number.")
	        );

	        preserveFormValues(
	                request,
	                id,
	                rollNumber,
	                name,
	                email,
	                course,
	                ageParameter
	        );

	        response.setStatus(
	                HttpServletResponse.SC_BAD_REQUEST
	        );

	        request.getRequestDispatcher(
	                "/WEB-INF/views/students/edit.jsp"
	        ).forward(request, response);

	        return;
	    }

	    Student student = new Student();

	    student.setId(id);
	    student.setRollNumber(rollNumber);
	    student.setName(name);
	    student.setEmail(email);
	    student.setCourse(course);
	    student.setAge(age);

	    try {

	        boolean updated =
	                studentService.updateStudent(student);

	        if (updated) {

	            response.sendRedirect(
	                    request.getContextPath() + "/students"
	            );

	        } else {

	            response.sendError(
	                    HttpServletResponse.SC_NOT_FOUND,
	                    "Student not found."
	            );
	        }

	    } catch (StudentValidationException e) {

	        request.setAttribute(
	                "errors",
	                e.getErrors()
	        );

	        preserveFormValues(
	                request,
	                id,
	                rollNumber,
	                name,
	                email,
	                course,
	                ageParameter
	        );

	        response.setStatus(
	                HttpServletResponse.SC_BAD_REQUEST
	        );

	        request.getRequestDispatcher(
	                "/WEB-INF/views/students/edit.jsp"
	        ).forward(request, response);
	    
	    
	    } catch(DuplicateStudentException e) {
	    	
	    	request.setAttribute("errors", java.util.List.of(e.getMessage()));
	    	
	    	
	    	preserveFormValues(
	    			request,
	    			id,
	    			rollNumber,
	    			name,
	    			email,
	    			course,
	    			ageParameter);
	    	
	    	
	    	response.setStatus(HttpServletResponse.SC_CONFLICT);
	    	
	    	
	    	request.getRequestDispatcher("WEB-INF/views/students/edit.jsp").forward(request, response);
	    	
	    }
	}
	
	
	
	
	
	
	
	private void preserveFormValues(
			HttpServletRequest request,
			int id,
			String rollNumber,
			String name,
			String email,
			String course,
			String age) {
		
		
		
		request.setAttribute("formId", id);
		
		request.setAttribute("formRollNumber", HtmlUtil.escapeHtml(rollNumber));
		
		request.setAttribute("formName", HtmlUtil.escapeHtml(name));
		
		request.setAttribute("formEmail", HtmlUtil.escapeHtml(email));
		
		request.setAttribute("formCourse", HtmlUtil.escapeHtml(course));
		
		request.setAttribute("formAge", HtmlUtil.escapeHtml(age));
	}

}
