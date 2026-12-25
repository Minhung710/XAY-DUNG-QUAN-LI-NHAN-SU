package com.qlns.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL =
        "jdbc:mysql://localhost:3306/QuanLyNhanSu?useSSL=false&serverTimezone=Asia/Ho_Chi_Minh&characterEncoding=UTF-8";

    private record Credentials(String username, String password) {}
    private static volatile Credentials credentials;

    // Authenticate against MySQL before allowing access to the application.
    public static void login(String username, char[] password) throws SQLException {
        String value = new String(password);
        try (Connection ignored = DriverManager.getConnection(URL, username, value)) {
            credentials = new Credentials(username, value);
        }
    }

    public static Connection getConnection() {
        Credentials current = credentials;
        if (current == null) return null;
        try {
            return DriverManager.getConnection(URL, current.username(), current.password());
        } catch (SQLException e) {
            System.err.println("Không thể kết nối MySQL. Mã lỗi: " + e.getErrorCode());
            return null;
        }
    }

    private DBConnection() {}
}
