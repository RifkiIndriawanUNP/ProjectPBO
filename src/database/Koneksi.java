// src/database/Koneksi.java
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static Connection connection;
    private static final String URL = "jdbc:mysql://localhost:3306/db_penjualan?autoReconnect=true&useSSL=false&serverTimezone=Asia/Jakarta&allowPublicKeyRetrieval=true&useUnicode=true&characterEncoding=UTF-8&connectTimeout=0&socketTimeout=0";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";
    
    public static Connection getConnection() {
        try {
            // SELALU bikin koneksi baru setiap kali diminta
            if (connection == null || connection.isClosed()) {
                createNewConnection();
            } else {
                // Test koneksi masih hidup
                if (!connection.isValid(3)) {
                    System.out.println("Koneksi mati, buat baru...");
                    try { connection.close(); } catch (SQLException e) {}
                    connection = null;
                    createNewConnection();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error check: " + e.getMessage());
            connection = null;
            createNewConnection();
        }
        return connection;
    }
    
    private static void createNewConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            java.util.Properties props = new java.util.Properties();
            props.setProperty("user", USERNAME);
            props.setProperty("password", PASSWORD);
            props.setProperty("autoReconnect", "true");
            props.setProperty("maxReconnects", "5");
            props.setProperty("initialTimeout", "2");
            
            connection = DriverManager.getConnection(URL, props);
            connection.setAutoCommit(true);
            
            System.out.println("Koneksi database berhasil!");
            
        } catch (Exception e) {
            System.err.println("Gagal konek: " + e.getMessage());
            connection = null;
        }
    }
    
    public static void closeConnection() {
        if (connection != null) {
            try {
                if (!connection.isClosed()) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println("Error close: " + e.getMessage());
            } finally {
                connection = null;
            }
        }
    }
    
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}