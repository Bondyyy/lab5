package vn.edu.uit.lab5.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import vn.edu.uit.lab5.config.DBConnection;
import vn.edu.uit.lab5.model.entity.ThuPhi;

public class ThuPhiModel {
    public boolean insertThuPhi(ThuPhi thuPhi, Connection con) throws SQLException {
        String sql = "INSERT INTO THUPHI (MAKB, MADV, SOLUONG, THANHTIEN) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, thuPhi.getMaKB());
            pres.setString(2, thuPhi.getMaDV());
            pres.setInt(3, thuPhi.getSoLuong());
            pres.setLong(4, thuPhi.getThanhTien());
            return pres.executeUpdate() > 0;
        }
    }

    public List<ThuPhi> getThuPhiByMaKB(String maKB) {
        List<ThuPhi> thuPhis = new ArrayList<>();
        String sql = """
                SELECT tp.MAKB, tp.MADV, dv.TENDV, dv.DONGIA, tp.SOLUONG, tp.THANHTIEN
                FROM THUPHI tp
                JOIN DICHVU dv ON tp.MADV = dv.MADV
                WHERE tp.MAKB = ?
                ORDER BY dv.TENDV
                """;
        try (Connection con = DBConnection.getQLKBConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, maKB);
            try (ResultSet rs = pres.executeQuery()) {
                while (rs.next()) {
                    thuPhis.add(new ThuPhi(
                            rs.getString("MAKB"),
                            rs.getString("MADV"),
                            rs.getString("TENDV"),
                            rs.getLong("DONGIA"),
                            rs.getInt("SOLUONG"),
                            rs.getLong("THANHTIEN")
                    ));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return thuPhis;
    }

    public long calculateTotal(String maKB) {
        String sql = "SELECT COALESCE(SUM(THANHTIEN), 0) AS TONGTIEN FROM THUPHI WHERE MAKB = ?";
        try (Connection con = DBConnection.getQLKBConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, maKB);
            try (ResultSet rs = pres.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong("TONGTIEN");
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return 0L;
    }
}
