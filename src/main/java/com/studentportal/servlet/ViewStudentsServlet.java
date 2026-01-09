package com.studentportal.servlet;

import com.studentportal.dao.StudentDAO;
import com.studentportal.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet to view all students
 */
@WebServlet("/viewStudents")
public class ViewStudentsServlet extends HttpServlet {
    
    private StudentDAO studentDAO;
    
    @Override
    public void init() throws ServletException {
        studentDAO = new StudentDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Retrieve all students from database
        List<Student> students = studentDAO.getAllStudents();
        
        // Set students list as request attribute
        request.setAttribute("students", students);
        
        // Forward to view students page
        request.getRequestDispatcher("/viewStudents.jsp").forward(request, response);
    }
}