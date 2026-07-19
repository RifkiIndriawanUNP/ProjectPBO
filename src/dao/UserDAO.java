// src/dao/UserDAO.java
package dao;

import database.Koneksi;
import entity.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO implements InterfaceDAO<User> {
    
    @Override
    public void insert(User user) throws Exception {
        String sql = "INSERT INTO users (username, password, nama_lengkap, role) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = Koneksi.getConnection();
            if (conn == null) throw new Exception("Koneksi database gagal!");
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getNamaLengkap());
            pstmt.setString(4, user.getRole());
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal insert user: " + e.getMessage());
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        }
    }
    
    @Override
    public void update(User user) throws Exception {
        String sql = "UPDATE users SET username=?, password=?, nama_lengkap=?, role=? WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = Koneksi.getConnection();
            if (conn == null) throw new Exception("Koneksi database gagal!");
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getNamaLengkap());
            pstmt.setString(4, user.getRole());
            pstmt.setInt(5, user.getId());
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal update user: " + e.getMessage());
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        }
    }
    
    @Override
    public void delete(int id) throws Exception {
        String sql = "DELETE FROM users WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = Koneksi.getConnection();
            if (conn == null) throw new Exception("Koneksi database gagal!");
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal delete user: " + e.getMessage());
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        }
    }
    
    @Override
    public User findById(int id) throws Exception {
        String sql = "SELECT * FROM users WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = Koneksi.getConnection();
            if (conn == null) throw new Exception("Koneksi database gagal!");
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("nama_lengkap"),
                    rs.getString("role")
                );
            }
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal mencari user: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        }
        return null;
    }
    
    @Override
    public List<User> findAll() throws Exception {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = Koneksi.getConnection();
            if (conn == null) throw new Exception("Koneksi database gagal!");
            
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                users.add(new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("nama_lengkap"),
                    rs.getString("role")
                ));
            }
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal mengambil data user: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (stmt != null) stmt.close(); } catch (SQLException e) {}
        }
        return users;
    }
    
    public User login(String username, String password) throws Exception {
        String sql = "SELECT * FROM users WHERE username=? AND password=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = Koneksi.getConnection();
            if (conn == null) throw new Exception("Koneksi database gagal!");
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("nama_lengkap"),
                    rs.getString("role")
                );
            }
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal login: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        }
        return null;
    }
}