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
 * Servlet to handle updating student details
 */
@WebServlet("/updateStudent")
public class UpdateStudentServlet extends HttpServlet {
    
    private StudentDAO studentDAO;
    
    @Override
    public void init() throws ServletException {
        studentDAO = new StudentDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get student ID from request
        int studentId = Integer.parseInt(request.getParameter("id"));
        
        // Retrieve student details
        Student student = studentDAO.getStudentById(studentId);
        
        // Set student as request attribute
        request.setAttribute("student", student);
        
        // Forward to update page
        request.getRequestDispatcher("/updateStudent.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get updated student details from form
        int studentId = Integer.parseInt(request.getParameter("studentId"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");
        
        // Create Student object with updated data
        Student student = new Student();
        student.setStudentId(studentId);
        student.setName(name);
        student.setEmail(email);
        student.setCourse(course);
        
        // Update student in database
        boolean isUpdated = studentDAO.updateStudent(student);
        
        if (isUpdated) {
            response.sendRedirect(request.getContextPath() + "/viewStudents");
        } else {
            request.setAttribute("errorMessage", "Failed to update student.");
            request.setAttribute("student", student);
            request.getRequestDispatcher("/updateStudent.jsp").forward(request, response);
        }
    }
}