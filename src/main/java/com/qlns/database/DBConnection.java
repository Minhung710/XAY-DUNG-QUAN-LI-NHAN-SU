package com.qlns.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/QuanLyNhanSu?useSSL=false&serverTimezone=Asia/Ho_Chi_Minh&characterEncoding=UTF-8";

    private static final String USER = "root";

    private static final String PASSWORD = "Mh710@2006";

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("Ket noi MySQL thanh cong!");

            return conn;

        } catch (SQLException e) {
            System.out.println("Loi ket noi MySQL:");
            e.printStackTrace();

            return null;
        }
    }
}
