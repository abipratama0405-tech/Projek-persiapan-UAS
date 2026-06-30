/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.Course;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import convig.DBConnection;

/**
 *
 * @author ABI-PRATAMA
 */
public class CourseDAO {
    private Connection connection;
    public CourseDAO(){
        try{
            connection = DBConnection.getConnection();
        }catch(SQLException ex) {
            Logger.getLogger(CourseDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public int create(Course course) {
        try {
        String sql = "INSERT INTO courses (CourseCode, CourseName, SKS, Semester) VALUES (?,?,?,?)";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, course.getCourseCode());
        stmt.setString(2, course.getCourseName());
        stmt.setInt(3, course.getSKS());
        stmt.setInt(4, course.getSemester());
            stmt.executeUpdate();
            return 1;

        } catch (SQLException e) {
             e.printStackTrace();
            return 0;
        }
    }
    
    public List<Course> getCourse(){
      List<Course> courses = new ArrayList<>();
      
      try {
          String sql = "SELECT * FROM courses";
          PreparedStatement stmt=connection.prepareStatement(sql);
          
          ResultSet rs = stmt.executeQuery();
          while (rs.next()) {
              String code = rs.getString("CourseCode");
              String name = rs.getString("CourseName");
              int sks = rs.getInt("SKS");
              int semester = rs.getInt("Semester");
              
              courses.add(new Course(code, name, sks, semester));
            }
        }catch(SQLException e) {
          e.printStackTrace();
        }
        return courses;
    }
    
    public int update(Course course, String courseCode) {
        try{
           String sql = "UPDATE courses SET CourseCode=?, CourseName=?, SKS=?, Semester=? WHERE CourseCode=?";
           PreparedStatement stmt=connection.prepareStatement(sql);
           stmt.setString(1, course.getCourseCode());
           stmt.setString(2, course.getCourseName());
           stmt.setInt(3, course.getSKS());
           stmt.setInt(4, course.getSemester());
           stmt.setString(5, courseCode);
           stmt.executeUpdate();
           return 1;
        }catch (SQLException e) {
            return 0;
        }
    }
    
    public int delate(String courseCode) {
        try {
            String sql =  "DELETE FROM courses WHERE CourseCode=?";
            PreparedStatement stmt=connection.prepareStatement(sql);
            stmt.setString(1, courseCode);
            stmt.executeUpdate();
            return 1;
            
        }catch (SQLException e) {
            return 0;
        }
    }
}