package com.sms.test;

import java.util.List;

import com.sms.dao.StudentDAO;
import com.sms.dao.impl.StudentDAOImpl;
import com.sms.model.Student;

public class StudentDAOTest {

    public static void main(String[] args) {

        StudentDAO dao =
                new StudentDAOImpl();

        List<Student> students =
                dao.getAllStudents();

        for(Student s : students) {

            System.out.println(
                    s.getId() + " " +
                    s.getName()
            );
        }
    }
}