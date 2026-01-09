package com.studentportal.dao;

import com.studentportal.model.Student;
import com.studentportal.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Student CRUD operations
 * All SQL queries use PreparedStatement for security
 */
public class StudentDAO {
    
    /**
     * Adds a new student to the database
     * @param student Student object to add
     * @return true if successful, false otherwise
     */
    public boolean addStudent(Student student) {
        Connection connection = null;
        PreparedStatement statement = null;
        boolean isAdded = false;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "INSERT INTO students (name, email, course) VALUES (?, ?, ?)";
            statement = connection.prepareStatement(sql);
            
            statement.setString(1, student.getName());
            statement.setString(2, student.getEmail());
            statement.setString(3, student.getCourse());
            
            int rowsAffected = statement.executeUpdate();
            isAdded = rowsAffected > 0;
            
            System.out.println("Student added successfully: " + student.getName());
            
        } catch (SQLException e) {
            System.err.println("Error adding student: " + e.getMessage());
            e.printStackTrace();
            
            // Check if it's a duplicate email error
            if (e.getMessage().contains("Duplicate entry")) {
                throw new RuntimeException("Email already exists. Please use a different email.");
            } else {
                throw new RuntimeException("Database error: " + e.getMessage());
            }
        } finally {
            try {
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                System.err.println("Error closing database resources: " + e.getMessage());
            }
        }
        
        return isAdded;
    }
    
    /**
     * Retrieves all students from the database
     * @return List of all Student objects
     */
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "SELECT * FROM students ORDER BY student_id DESC";
            statement = connection.prepareStatement(sql);
            resultSet = statement.executeQuery();
            
            while (resultSet.next()) {
                Student student = new Student();
                student.setStudentId(resultSet.getInt("student_id"));
                student.setName(resultSet.getString("name"));
                student.setEmail(resultSet.getString("email"));
                student.setCourse(resultSet.getString("course"));
                students.add(student);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return students;
    }
    
    /**
     * Retrieves a specific student by ID
     * @param studentId ID of the student
     * @return Student object or null if not found
     */
    public Student getStudentById(int studentId) {
        Student student = null;
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "SELECT * FROM students WHERE student_id = ?";
            statement = connection.prepareStatement(sql);
            statement.setInt(1, studentId);
            resultSet = statement.executeQuery();
            
            if (resultSet.next()) {
                student = new Student();
                student.setStudentId(resultSet.getInt("student_id"));
                student.setName(resultSet.getString("name"));
                student.setEmail(resultSet.getString("email"));
                student.setCourse(resultSet.getString("course"));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return student;
    }
    
    /**
     * Updates an existing student's information
     * @param student Student object with updated data
     * @return true if successful, false otherwise
     */
    public boolean updateStudent(Student student) {
        Connection connection = null;
        PreparedStatement statement = null;
        boolean isUpdated = false;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "UPDATE students SET name = ?, email = ?, course = ? WHERE student_id = ?";
            statement = connection.prepareStatement(sql);
            
            statement.setString(1, student.getName());
            statement.setString(2, student.getEmail());
            statement.setString(3, student.getCourse());
            statement.setInt(4, student.getStudentId());
            
            int rowsAffected = statement.executeUpdate();
            isUpdated = rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return isUpdated;
    }
    
    /**
     * Deletes a student from the database
     * @param studentId ID of the student to delete
     * @return true if successful, false otherwise
     */
    public boolean deleteStudent(int studentId) {
        Connection connection = null;
        PreparedStatement statement = null;
        boolean isDeleted = false;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "DELETE FROM students WHERE student_id = ?";
            statement = connection.prepareStatement(sql);
            statement.setInt(1, studentId);
            
            int rowsAffected = statement.executeUpdate();
            isDeleted = rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return isDeleted;
    }
}