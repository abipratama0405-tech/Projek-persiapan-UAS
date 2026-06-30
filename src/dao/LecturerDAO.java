/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import convig.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Lecturer;

/**
 *
 * @author ABI-PRATAMA
 */
public class LecturerDAO {
     private Connection connection;

    public LecturerDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(LecturerDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public int create(Lecturer lecturer) {
        try {
            String sql =  "INSERT INTO lectures(idCard,name,nidn,expertise) VALUES(?,?,?,?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
             

        stmt.setString(1, lecturer.getCardID());
        stmt.setString(2, lecturer.getName());
        stmt.setString(3, lecturer.getNidn());
        stmt.setString(4, lecturer.getExpertise());
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public List<Lecturer> getAll() {
        List<Lecturer> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM lectures";
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String idCard = rs.getString("idCard");
            String name = rs.getString("name");
            String nidn = rs.getString("nidn");
            String expertise = rs.getString("expertise");

            list.add(new Lecturer(
                    idCard,
                    name,
                    nidn,
                    expertise));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int update(Lecturer lecturer, String nidn) {
        try {
            String sql = "UPDATE lectures SET idCard=?, name=?, nidn=?, expertise=? WHERE nidn=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, lecturer.getCardID());
            stmt.setString(2, lecturer.getName());
            stmt.setString(3, lecturer.getNidn());
            stmt.setString(4, lecturer.getExpertise());
            stmt.setString(5, nidn);

            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            return 0;
        }
    }

    public int delete(String nidn) {
        try {
            String sql = "DELETE FROM lectures WHERE nidn=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, nidn);
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            return 0;
        }
    }
}
