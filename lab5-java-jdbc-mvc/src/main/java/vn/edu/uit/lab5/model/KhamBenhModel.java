package vn.edu.uit.lab5.model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import vn.edu.uit.lab5.config.DBConnection;
import vn.edu.uit.lab5.model.entity.KhamBenh;
import vn.edu.uit.lab5.model.entity.ThuPhi;
import vn.edu.uit.lab5.util.DateUtil;

public class KhamBenhModel {
    private final ThuPhiModel thuPhiModel = new ThuPhiModel();

    public String generateNextMaKB() {
        String sql = "SELECT COALESCE(MAX(CAST(SUBSTRING(MAKB, 3) AS UNSIGNED)), 0) + 1 AS NEXT_ID FROM KHAMBENH";
        try (Connection con = DBConnection.getQLKBConnection();
             PreparedStatement pres = con.prepareStatement(sql);
             ResultSet rs = pres.executeQuery()) {
            if (rs.next()) {
                return String.format("KB%04d", rs.getInt("NEXT_ID"));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return "KB0001";
    }

    public boolean datLichKham(KhamBenh khamBenh) {
        String sql = """
                INSERT INTO KHAMBENH (MAKB, MABN, MABS, NGAYKHAM, YEUCAUKHAM, KETLUAN, THANHTOAN)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection con = DBConnection.getQLKBConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, khamBenh.getMaKB());
            pres.setString(2, khamBenh.getMaBN());
            pres.setString(3, khamBenh.getMaBS());
            pres.setDate(4, DateUtil.toSqlDate(khamBenh.getNgayKham()));
            pres.setString(5, khamBenh.getYeuCauKham());
            pres.setString(6, khamBenh.getKetLuan());
            pres.setBoolean(7, khamBenh.isThanhToan());
            return pres.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public List<KhamBenh> findUnpaidByDoctorAndDate(String maBS, LocalDate ngayKham) {
        List<KhamBenh> khamBenhs = new ArrayList<>();
        String sql = """
                SELECT kb.MAKB, kb.MABN, kb.MABS, kb.NGAYKHAM, kb.YEUCAUKHAM, kb.KETLUAN, kb.THANHTOAN,
                       bn.TENBN, bs.TENBS
                FROM KHAMBENH kb
                JOIN BENHNHAN bn ON kb.MABN = bn.MABN
                JOIN BACSI bs ON kb.MABS = bs.MABS
                WHERE kb.MABS = ? AND kb.NGAYKHAM = ? AND kb.THANHTOAN = FALSE
                ORDER BY bn.TENBN
                """;
        try (Connection con = DBConnection.getQLKBConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, maBS);
            pres.setDate(2, DateUtil.toSqlDate(ngayKham));
            try (ResultSet rs = pres.executeQuery()) {
                while (rs.next()) {
                    khamBenhs.add(mapKhamBenh(rs));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return khamBenhs;
    }

    public boolean updateKetLuan(String maKB, String ketLuan, Connection con) throws SQLException {
        String sql = "UPDATE KHAMBENH SET KETLUAN = ? WHERE MAKB = ?";
        try (PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, ketLuan);
            pres.setString(2, maKB);
            return pres.executeUpdate() > 0;
        }
    }

    public boolean themChiTietKhamBenh(String maKB, String ketLuan, List<ThuPhi> dsThuPhi) {
        try (Connection con = DBConnection.getQLKBConnection()) {
            boolean oldAutoCommit = con.getAutoCommit();
            try {
                con.setAutoCommit(false);
                boolean updated = updateKetLuan(maKB, ketLuan, con);
                if (!updated) {
                    con.rollback();
                    return false;
                }
                for (ThuPhi thuPhi : dsThuPhi) {
                    thuPhiModel.insertThuPhi(thuPhi, con);
                }
                con.commit();
                return true;
            } catch (SQLException ex) {
                con.rollback();
                ex.printStackTrace();
                return false;
            } finally {
                con.setAutoCommit(oldAutoCommit);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public KhamBenh findByBenhNhanAndDate(String maBN, LocalDate ngayKham) {
        String sql = """
                SELECT kb.MAKB, kb.MABN, kb.MABS, kb.NGAYKHAM, kb.YEUCAUKHAM, kb.KETLUAN, kb.THANHTOAN,
                       bn.TENBN, bs.TENBS
                FROM KHAMBENH kb
                JOIN BENHNHAN bn ON kb.MABN = bn.MABN
                JOIN BACSI bs ON kb.MABS = bs.MABS
                WHERE kb.MABN = ? AND kb.NGAYKHAM = ?
                ORDER BY kb.MAKB DESC
                LIMIT 1
                """;
        try (Connection con = DBConnection.getQLKBConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setString(1, maBN);
            pres.setDate(2, DateUtil.toSqlDate(ngayKham));
            try (ResultSet rs = pres.executeQuery()) {
                if (rs.next()) {
                    return mapKhamBenh(rs);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public boolean updateThanhToan(String maKB, boolean thanhToan) {
        String sql = "UPDATE KHAMBENH SET THANHTOAN = ? WHERE MAKB = ?";
        try (Connection con = DBConnection.getQLKBConnection();
             PreparedStatement pres = con.prepareStatement(sql)) {
            pres.setBoolean(1, thanhToan);
            pres.setString(2, maKB);
            return pres.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    private KhamBenh mapKhamBenh(ResultSet rs) throws SQLException {
        Date sqlDate = rs.getDate("NGAYKHAM");
        KhamBenh khamBenh = new KhamBenh(
                rs.getString("MAKB"),
                rs.getString("MABN"),
                rs.getString("MABS"),
                DateUtil.fromSqlDate(sqlDate),
                rs.getString("YEUCAUKHAM"),
                rs.getString("KETLUAN"),
                rs.getBoolean("THANHTOAN")
        );
        khamBenh.setTenBenhNhan(rs.getString("TENBN"));
        khamBenh.setTenBacSi(rs.getString("TENBS"));
        return khamBenh;
    }
}
