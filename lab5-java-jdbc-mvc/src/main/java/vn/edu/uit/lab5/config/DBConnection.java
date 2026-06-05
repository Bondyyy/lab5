package vn.edu.uit.lab5.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DBConnection {
    private DBConnection() {
    }

    public static Connection getQLSPConnection() throws SQLException {
        return getConnection(DatabaseType.QLSP);
    }

    public static Connection getQLKBConnection() throws SQLException {
        return getConnection(DatabaseType.QLKB);
    }

    private static Connection getConnection(DatabaseType databaseType) throws SQLException {
        Properties properties = loadProperties(databaseType.getPropertiesFile());
        String url = properties.getProperty("db.url");
        String user = properties.getProperty("db.user");
        String password = properties.getProperty("db.password");
        return DriverManager.getConnection(url, user, password);
    }

    private static Properties loadProperties(String fileName) {
        Properties properties = new Properties();
        try (InputStream inputStream = DBConnection.class.getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream == null) {
                throw new IllegalStateException("Không tìm thấy file cấu hình: " + fileName);
            }
            properties.load(inputStream);
            return properties;
        } catch (IOException ex) {
            throw new IllegalStateException("Không đọc được file cấu hình: " + fileName, ex);
        }
    }
}
