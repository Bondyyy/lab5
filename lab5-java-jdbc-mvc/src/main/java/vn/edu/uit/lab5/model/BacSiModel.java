package vn.edu.uit.lab5.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import vn.edu.uit.lab5.config.DBConnection;
import vn.edu.uit.lab5.model.entity.BacSi;

public class BacSiModel {
    public List<BacSi> getAllBacSi() {
        List<BacSi> bacSis = new ArrayList<>();
        String sql = "SELECT MABS, TENBS FROM BACSI ORDER BY TENBS";
        try (Connection con = DBConnection.getQLKBConnection();
             PreparedStatement pres = con.prepareStatement(sql);
             ResultSet rs = pres.executeQuery()) {
            while (rs.next()) {
                bacSis.add(new BacSi(rs.getString("MABS"), rs.getString("TENBS")));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return bacSis;
    }
}
