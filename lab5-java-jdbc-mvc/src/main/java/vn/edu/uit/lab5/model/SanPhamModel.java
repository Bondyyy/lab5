package vn.edu.uit.lab5.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import vn.edu.uit.lab5.config.DBConnection;
import vn.edu.uit.lab5.model.entity.SanPham;

public class SanPhamModel {
    public List<SanPham> getAll() {
        List<SanPham> sanPhams = new ArrayList<>();
        String sql = "SELECT MASP, TENSP, GIA FROM SANPHAM ORDER BY MASP";
        try (Connection con = DBConnection.getQLSPConnection();
             PreparedStatement pres = con.prepareStatement(sql);
             ResultSet rs = pres.executeQuery()) {
            while (rs.next()) {
                sanPhams.add(new SanPham(
                        rs.getString("MASP"),
                        rs.getString("TENSP"),
                        rs.getLong("GIA")
                ));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return sanPhams;
    }

    public boolean insert(SanPham sp) {
        String sql = "INSERT INTO SANPHAM (MASP, TENSP, GIA) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getQLSPConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, sp.getMaSP());
            pres.setString(2, sp.getTenSP());
            pres.setLong(3, sp.getGia());
            return pres.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public boolean update(SanPham sp) {
        String sql = "UPDATE SANPHAM SET TENSP = ?, GIA = ? WHERE MASP = ?";
        try (Connection con = DBConnection.getQLSPConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, sp.getTenSP());
            pres.setLong(2, sp.getGia());
            pres.setString(3, sp.getMaSP());
            return pres.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public boolean delete(String maSP) {
        String sql = "DELETE FROM SANPHAM WHERE MASP = ?";
        try (Connection con = DBConnection.getQLSPConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, maSP);
            return pres.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public SanPham findById(String maSP) {
        String sql = "SELECT MASP, TENSP, GIA FROM SANPHAM WHERE MASP = ?";
        try (Connection con = DBConnection.getQLSPConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, maSP);
            try (ResultSet rs = pres.executeQuery()) {
                if (rs.next()) {
                    return new SanPham(
                            rs.getString("MASP"),
                            rs.getString("TENSP"),
                            rs.getLong("GIA")
                    );
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
}
