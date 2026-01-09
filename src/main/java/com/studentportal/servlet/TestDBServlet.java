package com.studentportal.servlet;

import com.studentportal.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Test servlet to check database connectivity
 */
@WebServlet("/testdb")
public class TestDBServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<html><head><title>Database Test</title></head><body>");
        out.println("<h2>Database Connection Test</h2>");
        
        try {
            // Test database connection
            Connection connection = DBConnection.getConnection();
            out.println("<p style='color: green;'>✓ Database connection successful!</p>");
            
            // Test if database exists
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT DATABASE()");
            if (rs.next()) {
                out.println("<p>Current database: " + rs.getString(1) + "</p>");
            }
            
            // Test if users table exists and has data
            try {
                rs = stmt.executeQuery("SELECT COUNT(*) FROM users");
                if (rs.next()) {
                    out.println("<p>Users table exists with " + rs.getInt(1) + " records</p>");
                }
            } catch (Exception e) {
                out.println("<p style='color: red;'>Users table not found: " + e.getMessage() + "</p>");
            }
            
            // Test if students table exists
            try {
                rs = stmt.executeQuery("SELECT COUNT(*) FROM students");
                if (rs.next()) {
                    out.println("<p>Students table exists with " + rs.getInt(1) + " records</p>");
                }
            } catch (Exception e) {
                out.println("<p style='color: red;'>Students table not found: " + e.getMessage() + "</p>");
            }
            
            connection.close();
            
        } catch (Exception e) {
            out.println("<p style='color: red;'>✗ Database connection failed!</p>");
            out.println("<p>Error: " + e.getMessage() + "</p>");
            out.println("<p>Make sure:</p>");
            out.println("<ul>");
            out.println("<li>MySQL is running</li>");
            out.println("<li>Database 'student_portal_db' exists</li>");
            out.println("<li>Username and password are correct</li>");
            out.println("<li>MySQL JDBC driver is in classpath</li>");
            out.println("</ul>");
        }
        
        out.println("<p><a href='" + request.getContextPath() + "/dashboard.jsp'>Back to Dashboard</a></p>");
        out.println("</body></html>");
    }
}