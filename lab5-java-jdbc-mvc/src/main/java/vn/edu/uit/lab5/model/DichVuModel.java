package vn.edu.uit.lab5.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import vn.edu.uit.lab5.config.DBConnection;
import vn.edu.uit.lab5.model.entity.DichVu;

public class DichVuModel {
    public List<DichVu> getAllDichVu() {
        List<DichVu> dichVus = new ArrayList<>();
        String sql = "SELECT MADV, TENDV, DONGIA FROM DICHVU ORDER BY TENDV";
        try (Connection con = DBConnection.getQLKBConnection();
             PreparedStatement pres = con.prepareStatement(sql);
             ResultSet rs = pres.executeQuery()) {
            while (rs.next()) {
                dichVus.add(new DichVu(
                        rs.getString("MADV"),
                        rs.getString("TENDV"),
                        rs.getLong("DONGIA")
                ));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return dichVus;
    }
}
