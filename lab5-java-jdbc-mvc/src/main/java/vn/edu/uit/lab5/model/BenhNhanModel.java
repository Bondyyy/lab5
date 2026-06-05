package vn.edu.uit.lab5.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import vn.edu.uit.lab5.config.DBConnection;
import vn.edu.uit.lab5.model.entity.BenhNhan;
import vn.edu.uit.lab5.util.DateUtil;

public class BenhNhanModel {
    public boolean addBenhNhan(BenhNhan benhNhan) {
        String sql = "INSERT INTO BENHNHAN (MABN, TENBN, NGSINH, DCHI, DTHOAI, GIOITINH) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getQLKBConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, benhNhan.getMaBN());
            pres.setString(2, benhNhan.getTenBN());
            pres.setDate(3, DateUtil.toSqlDate(benhNhan.getNgaySinh()));
            pres.setString(4, benhNhan.getDiaChi());
            pres.setString(5, benhNhan.getDienThoai());
            pres.setBoolean(6, benhNhan.isGioiTinh());
            return pres.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public BenhNhan findById(String maBN) {
        String sql = "SELECT MABN, TENBN, NGSINH, DCHI, DTHOAI, GIOITINH FROM BENHNHAN WHERE MABN = ?";
        try (Connection con = DBConnection.getQLKBConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, maBN);
            try (ResultSet rs = pres.executeQuery()) {
                if (rs.next()) {
                    return new BenhNhan(
                            rs.getString("MABN"),
                            rs.getString("TENBN"),
                            DateUtil.fromSqlDate(rs.getDate("NGSINH")),
                            rs.getString("DCHI"),
                            rs.getString("DTHOAI"),
                            rs.getBoolean("GIOITINH")
                    );
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
}
