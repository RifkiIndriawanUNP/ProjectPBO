// src/dao/BarangDAO.java
package dao;

import database.Koneksi;
import entity.Barang;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BarangDAO implements InterfaceDAO<Barang> {
    
    @Override
    public List<Barang> findAll() throws Exception {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT * FROM barang";
        
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = Koneksi.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Barang b = new Barang(
                    rs.getInt("id"),
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getDouble("harga"),
                    rs.getInt("stok")
                );
                list.add(b);
            }
        } catch (SQLException e) {
            throw new Exception("Error: " + e.getMessage());
        } finally {
            // TUTUP SEMUA
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (stmt != null) stmt.close(); } catch (SQLException e) {}
            try { if (conn != null) conn.close(); } catch (SQLException e) {}
        }
        return list;
    }
    
    @Override
    public void insert(Barang barang) throws Exception {
        String sql = "INSERT INTO barang (kode, nama, harga, stok) VALUES (?, ?, ?, ?)";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = Koneksi.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, barang.getKode());
            pstmt.setString(2, barang.getNama());
            pstmt.setDouble(3, barang.getHarga());
            pstmt.setInt(4, barang.getStok());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error: " + e.getMessage());
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
            try { if (conn != null) conn.close(); } catch (SQLException e) {}
        }
    }
    
    @Override
    public void update(Barang barang) throws Exception {
        String sql = "UPDATE barang SET kode=?, nama=?, harga=?, stok=? WHERE id=?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = Koneksi.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, barang.getKode());
            pstmt.setString(2, barang.getNama());
            pstmt.setDouble(3, barang.getHarga());
            pstmt.setInt(4, barang.getStok());
            pstmt.setInt(5, barang.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error: " + e.getMessage());
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
            try { if (conn != null) conn.close(); } catch (SQLException e) {}
        }
    }
    
    @Override
    public void delete(int id) throws Exception {
        String sql = "DELETE FROM barang WHERE id=?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = Koneksi.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error: " + e.getMessage());
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
            try { if (conn != null) conn.close(); } catch (SQLException e) {}
        }
    }
    
    @Override
    public Barang findById(int id) throws Exception {
        String sql = "SELECT * FROM barang WHERE id=?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = Koneksi.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Barang(
                    rs.getInt("id"),
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getDouble("harga"),
                    rs.getInt("stok")
                );
            }
        } catch (SQLException e) {
            throw new Exception("Error: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
            try { if (conn != null) conn.close(); } catch (SQLException e) {}
        }
        return null;
    }
    
    public List<Barang> search(String keyword) throws Exception {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT * FROM barang WHERE nama LIKE ? OR kode LIKE ?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = Koneksi.getConnection();
            pstmt = conn.prepareStatement(sql);
            String kw = "%" + keyword + "%";
            pstmt.setString(1, kw);
            pstmt.setString(2, kw);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                list.add(new Barang(
                    rs.getInt("id"),
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getDouble("harga"),
                    rs.getInt("stok")
                ));
            }
        } catch (SQLException e) {
            throw new Exception("Error: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
            try { if (conn != null) conn.close(); } catch (SQLException e) {}
        }
        return list;
    }
}