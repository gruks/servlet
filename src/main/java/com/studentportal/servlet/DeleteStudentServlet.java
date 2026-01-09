package com.studentportal.servlet;

import com.studentportal.dao.StudentDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet to handle deleting students
 */
@WebServlet("/deleteStudent")
public class DeleteStudentServlet extends HttpServlet {
    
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
        
        // Delete student from database
        studentDAO.deleteStudent(studentId);
        
        // Redirect back to view students page
        response.sendRedirect(request.getContextPath() + "/viewStudents");
    }
}