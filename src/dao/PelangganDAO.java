// src/dao/PelangganDAO.java
package dao;

import database.Koneksi;
import entity.Pelanggan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PelangganDAO implements InterfaceDAO<Pelanggan> {
    
    @Override
    public void insert(Pelanggan pelanggan) throws Exception {
        String sql = "INSERT INTO pelanggan (kode, nama, alamat, telepon) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = Koneksi.getConnection();
            if (conn == null) throw new Exception("Koneksi database gagal!");
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, pelanggan.getKode());
            pstmt.setString(2, pelanggan.getNama());
            pstmt.setString(3, pelanggan.getAlamat());
            pstmt.setString(4, pelanggan.getTelepon());
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal insert pelanggan: " + e.getMessage());
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        }
    }
    
    @Override
    public void update(Pelanggan pelanggan) throws Exception {
        String sql = "UPDATE pelanggan SET kode=?, nama=?, alamat=?, telepon=? WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = Koneksi.getConnection();
            if (conn == null) throw new Exception("Koneksi database gagal!");
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, pelanggan.getKode());
            pstmt.setString(2, pelanggan.getNama());
            pstmt.setString(3, pelanggan.getAlamat());
            pstmt.setString(4, pelanggan.getTelepon());
            pstmt.setInt(5, pelanggan.getId());
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal update pelanggan: " + e.getMessage());
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        }
    }
    
    @Override
    public void delete(int id) throws Exception {
        String sql = "DELETE FROM pelanggan WHERE id=?";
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
            throw new Exception("Gagal delete pelanggan: " + e.getMessage());
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        }
    }
    
    @Override
    public Pelanggan findById(int id) throws Exception {
        String sql = "SELECT * FROM pelanggan WHERE id=?";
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
                return new Pelanggan(
                    rs.getInt("id"),
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("telepon")
                );
            }
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal mencari pelanggan: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        }
        return null;
    }
    
    @Override
    public List<Pelanggan> findAll() throws Exception {
        List<Pelanggan> list = new ArrayList<>();
        String sql = "SELECT * FROM pelanggan";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = Koneksi.getConnection();
            if (conn == null) throw new Exception("Koneksi database gagal!");
            
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                list.add(new Pelanggan(
                    rs.getInt("id"),
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("telepon")
                ));
            }
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal mengambil data pelanggan: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (stmt != null) stmt.close(); } catch (SQLException e) {}
        }
        return list;
    }
    
    public List<Pelanggan> search(String keyword) throws Exception {
        List<Pelanggan> list = new ArrayList<>();
        String sql = "SELECT * FROM pelanggan WHERE nama LIKE ? OR kode LIKE ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = Koneksi.getConnection();
            if (conn == null) throw new Exception("Koneksi database gagal!");
            
            String searchTerm = "%" + keyword + "%";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, searchTerm);
            pstmt.setString(2, searchTerm);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                list.add(new Pelanggan(
                    rs.getInt("id"),
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("telepon")
                ));
            }
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal mencari pelanggan: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        }
        return list;
    }
}