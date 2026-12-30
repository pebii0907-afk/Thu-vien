package com.thuvien.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection - Lớp tiện ích kết nối cơ sở dữ liệu MySQL THUVIEN.
 */
public class DBConnection {

    private static final String HOST = "localhost";
    private static final int PORT = 3306;
    private static final String DB_NAME = "THUVIEN";
    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NAME
            + "?useUnicode=true&characterEncoding=UTF-8&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Ho_Chi_Minh";
    private static final String USER = "root";
    private static final String PASSWORD = "123456";

    /**
     * Mở và trả về kết nối tới database THUVIEN.
     */
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Khong tim thay MySQL JDBC Driver (mysql-connector-j).", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * Đóng kết nối an toàn.
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                if (!conn.isClosed()) {
                    conn.close();
                }
            } catch (SQLException e) {
                System.err.println("Loi khi dong ket noi: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("Ket noi thanh cong toi MySQL database: " + conn.getCatalog());
            } else {
                System.out.println("Ket noi that bai.");
            }
        } catch (SQLException e) {
            System.err.println("Loi ket noi MySQL: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
