package com.studentportal.servlet;

import com.studentportal.dao.StudentDAO;
import com.studentportal.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet to handle adding new students
 */
@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {
    
    private StudentDAO studentDAO;
    
    @Override
    public void init() throws ServletException {
        studentDAO = new StudentDAO();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get student details from form
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");
        
        // Create Student object
        Student student = new Student();
        student.setName(name);
        student.setEmail(email);
        student.setCourse(course);
        
        // Add student to database
        boolean isAdded = studentDAO.addStudent(student);
        
        if (isAdded) {
            request.setAttribute("successMessage", "Student added successfully!");
        } else {
            request.setAttribute("errorMessage", "Failed to add student. Please try again.");
        }
        
        // Forward back to add student page
        request.getRequestDispatcher("/addStudent.jsp").forward(request, response);
    }
}