package vn.edu.uit.lab5.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import vn.edu.uit.lab5.config.DBConnection;

public class UserModel {
    public boolean checkLogin(String username, String password) {
        String sql = "SELECT 1 FROM `USER` WHERE USERNAME = ? AND PASSWORD = ?";
        try (Connection con = DBConnection.getQLSPConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, username);
            pres.setString(2, password);
            try (ResultSet rs = pres.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public boolean existsUsername(String username) {
        String sql = "SELECT 1 FROM `USER` WHERE USERNAME = ?";
        try (Connection con = DBConnection.getQLSPConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, username);
            try (ResultSet rs = pres.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public boolean register(String username, String password) {
        String sql = "INSERT INTO `USER` (USERNAME, PASSWORD) VALUES (?, ?)";
        try (Connection con = DBConnection.getQLSPConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, username);
            pres.setString(2, password);
            return pres.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
}
