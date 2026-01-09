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
        
        try {
            // Get student details from form
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String course = request.getParameter("course");
            
            // Basic validation
            if (name == null || name.trim().isEmpty()) {
                request.setAttribute("errorMessage", "Student name is required.");
                request.getRequestDispatcher("/addStudent.jsp").forward(request, response);
                return;
            }
            
            if (email == null || email.trim().isEmpty()) {
                request.setAttribute("errorMessage", "Email is required.");
                request.getRequestDispatcher("/addStudent.jsp").forward(request, response);
                return;
            }
            
            if (course == null || course.trim().isEmpty()) {
                request.setAttribute("errorMessage", "Course is required.");
                request.getRequestDispatcher("/addStudent.jsp").forward(request, response);
                return;
            }
            
            // Create Student object
            Student student = new Student();
            student.setName(name.trim());
            student.setEmail(email.trim());
            student.setCourse(course.trim());
            
            // Add student to database
            boolean isAdded = studentDAO.addStudent(student);
            
            if (isAdded) {
                request.setAttribute("successMessage", "Student added successfully!");
                // Clear form data after successful submission
                request.setAttribute("clearForm", true);
            } else {
                request.setAttribute("errorMessage", "Failed to add student. Please check if email already exists.");
                // Keep form data for user convenience
                request.setAttribute("name", name);
                request.setAttribute("email", email);
                request.setAttribute("course", course);
            }
            
        } catch (Exception e) {
            // Log the error and show user-friendly message
            e.printStackTrace();
            request.setAttribute("errorMessage", "An error occurred: " + e.getMessage());
        }
        
        // Forward back to add student page
        request.getRequestDispatcher("/addStudent.jsp").forward(request, response);
    }
}