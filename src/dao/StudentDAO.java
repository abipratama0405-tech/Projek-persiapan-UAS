/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.Student;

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
public class StudentDAO {
    private Connection connection;
    public StudentDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public int create(Student student) {
        try {
            String sql = "INSERT INTO students (cardID, NIM, name, studiProgram) VALUES(?,?,?,?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, student.getCardID());
            stmt.setString(2, student.getNim());
            stmt.setString(3, student.getName());
            stmt.setString(4, student.getProgramstudy());
            stmt.executeUpdate();
            return 1;
            
        }catch (SQLException e) {
            return 0;
        }
    }
    
    public List<Student> getStudent(){
        List<Student> students = new ArrayList<>();
        
        try {
            String sql = "SELECT * FROM students";
            PreparedStatement stmt=connection.prepareStatement(sql);
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                int id = rs.getInt("StudentID");
                String CardID = rs.getString("CardID");
                String NIM = rs.getString("NIM");
                String name = rs.getString("name");
                String studiProgram = rs.getString("StudiProgram");
                
                students.add(new Student(CardID, name, NIM, studiProgram));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return students;
    }
    
    public int update(Student student, String nim){
        try{
            String sql = "UPDATE students SET cardID=?, NIM?,  name=?, studiProgram=? WHERE NIM=?";
            PreparedStatement stmt=connection.prepareStatement(sql);
            stmt.setString(1, student.getCardID());
            stmt.setString(2, student.getNim());
            stmt.setString(3, student.getName());
            stmt.setString(4, student.getProgramstudy());
            stmt.setString(5, nim);
            stmt.executeUpdate();
            return 1;
        }catch (SQLException e){
            return 0;
        }
    }
    
    public int delate(String nim){
        try {
            String sql = "DELETE FROM students  WHERE NIM=?";
            PreparedStatement stmt=connection.prepareStatement(sql);
            stmt.setString(1, nim);
            stmt.executeUpdate();
            return 1;
            
        }catch (SQLException e){
            return 0;
        }
        
    }
    
    public List<Student> search(String keyword){
    List<Student> students = new ArrayList<>();

    try{
        String sql = "SELECT * FROM students WHERE NIM LIKE ? OR name LIKE ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setString(1,"%"+keyword+"%");
        stmt.setString(2,"%"+keyword+"%");

        ResultSet rs = stmt.executeQuery();

        while(rs.next()){

            String cardID = rs.getString("cardID");
            String nim = rs.getString("NIM");
            String name = rs.getString("name");
            String studiProgram = rs.getString("studiProgram");

            students.add(new Student(cardID,name,nim,studiProgram));
        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return students;
}
    
}
