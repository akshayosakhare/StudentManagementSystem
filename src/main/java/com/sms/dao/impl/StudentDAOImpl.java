package com.sms.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.sms.dao.StudentDAO;
import com.sms.exception.DataAccessException;
import com.sms.exception.DuplicateStudentException;
import com.sms.model.Student;
import com.sms.util.DBUtil;

public class StudentDAOImpl implements StudentDAO {

	@Override
	public boolean addStudent(Student student) {
		// TODO Auto-generated method stub
		
		String sql = "INSERT INTO students "+
						"(roll_number,name,email,course,age) "+
						"VALUES(?,?,?,?,?)";
		
		try(
				
				
				Connection con = DBUtil.getConnection();
				
				PreparedStatement ps = con.prepareStatement(sql);
				
				) {
					
			
					ps.setString(1, student.getRollNumber());
					
					ps.setString(2, student.getName());
					
					ps.setString(3, student.getEmail());
					
					ps.setString(4, student.getCourse());
					
					ps.setInt(5, student.getAge());
					
					
					int rows = ps.executeUpdate();
					
					return rows > 0;
		} catch (SQLException e) {


			
			if("23000".equals(e.getSQLState()) && e.getErrorCode() == 1062) {
				
				throw new DuplicateStudentException();
			}
			
			throw new DataAccessException("unable to insert student", e);
		}
	}
	
	
	
	
	
	
	
	

	@Override
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		
		
		List<Student> students = new ArrayList<>();
		
		
		String sql = "SELECT * FROM students";
		
		
		try(
				Connection con = DBUtil.getConnection();
				
				PreparedStatement ps = con.prepareStatement(sql);
				
				ResultSet rs = ps.executeQuery();
				
				) {
					
			
					while(rs.next()) {
						Student student = new Student();
						
						student.setId(rs.getInt("id"));
						
						student.setRollNumber(rs.getString("roll_number"));
						
						student.setName(rs.getString("name"));
						
						student.setEmail(rs.getString("email"));
						
						student.setCourse(rs.getString("course"));
						
						student.setAge(rs.getInt("age"));
						
						
						students.add(student);
					}
		} catch (SQLException e) {
			throw new DataAccessException("unable to retrive students", e);
		}
		
		return students;
	}
	
	
	
	
	
	
	
	

	@Override
	public Student getStudentById(int id) {
		// TODO Auto-generated method stub
		
		
		String sql = "SELECT * FROM students WHERE id = ?";
		
		try (
				Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				){
			
				
				ps.setInt(1, id);
				
				try(ResultSet rs = ps.executeQuery()) {
					
					
					
					
					if(rs.next()) {
						Student student = new Student();
						
						student.setId(rs.getInt("id"));
						
						student.setRollNumber(rs.getString("roll_number"));
						
						student.setName(rs.getString("name"));
						
						student.setEmail(rs.getString("email"));
						
						student.setCourse(rs.getString("course"));
						
						student.setAge(rs.getInt("age"));
						
						return student;
					}
				}
				
		} catch (SQLException e) {
			throw new DataAccessException("unable to retrive student", e);
		}
		
		return null;
	}
	
	
	
	
	
	
	

	@Override
	public boolean updateStudent(Student student) {
		// TODO Auto-generated method stub
		
		String sql =
				"UPDATE students "+
						"SET roll_number = ?, "+
						"name = ?, "+
						"email = ?, "+
						"course = ?, "+
						"age = ? "+
						"WHERE id = ?";
		
		try (
				Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			
			
					ps.setString(1, student.getRollNumber());
					
					ps.setString(2, student.getName());
					
					ps.setString(3, student.getEmail());
					
					ps.setString(4, student.getCourse());
					
					ps.setInt(5, student.getAge());
					
					ps.setInt(6, student.getId());
					
					int rows = ps.executeUpdate();
					
					return rows > 0;
					
					
					
		} catch (SQLException e) {
			
			
			if("23000".equals(e.getSQLState()) && e.getErrorCode() == 1062) {
				
				throw new DuplicateStudentException();
			}
			
			throw new DataAccessException("unable to update student", e);
		}
	}

	
	
	
	
	@Override
	public boolean deleteStudent(int id) {
		// TODO Auto-generated method stub
		
		String sql = "DELETE FROM students WHERE id = ?";
		
		try(
				
				Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);){
			
						
						
					ps.setInt(1, id);
					
					
					int rows = ps.executeUpdate();
					
					return rows > 0;
		} catch(SQLException e) {
			throw new DataAccessException("unable to delete student", e);
		}
	}









	@Override
	public List<Student> searchStudents(String keyword) {
		// TODO Auto-generated method stub
		
		List<Student> students = new ArrayList<>();
		
		
		
		String sql = "select id, roll_number, name, email, course, age "
						+ " from students "
						+ " where name like ? or roll_number like ? "
						+ " order by id ";
		
		
		
		try (
				Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			
			
			String pattern = "%" + keyword + "%";
			
			
			ps.setString(1, pattern);
			ps.setString(2, pattern);
			
			
			try(ResultSet rs = ps.executeQuery()) {
				
				
				while(rs.next()) {
					
					Student student = new Student();
					
					student.setId(rs.getInt("id"));
					
					student.setRollNumber(rs.getString("roll_number"));
					
					student.setName(rs.getString("name"));
					
					student.setEmail(rs.getString("email"));
					
					student.setCourse(rs.getString("course"));
					
					student.setAge(rs.getInt("age"));
					
					
					students.add(student);
				}
			}
			
			
		} catch (SQLException e) {
			
			throw new DataAccessException("unable to search students", e);
		}
		
		
		return students;
	}
	

}
