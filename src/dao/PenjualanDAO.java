// src/dao/PenjualanDAO.java
package dao;

import database.Koneksi;
import entity.DetailPenjualan;
import entity.Penjualan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PenjualanDAO {
    
    public int insertPenjualan(Penjualan penjualan) throws Exception {
        String sql = "{CALL sp_insert_penjualan(?, ?, ?, ?, ?)}";
        Connection conn = null;
        CallableStatement cstmt = null;
        
        try {
            conn = Koneksi.getConnection();
            if (conn == null) throw new Exception("Koneksi database gagal!");
            
            cstmt = conn.prepareCall(sql);
            cstmt.setString(1, penjualan.getNoTransaksi());
            cstmt.setDate(2, new java.sql.Date(penjualan.getTanggal().getTime()));
            
            if (penjualan.getPelangganId() > 0) {
                cstmt.setInt(3, penjualan.getPelangganId());
            } else {
                cstmt.setNull(3, Types.INTEGER);
            }
            
            cstmt.setInt(4, penjualan.getUserId());
            cstmt.registerOutParameter(5, Types.INTEGER);
            cstmt.executeUpdate();
            
            return cstmt.getInt(5);
            
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal insert penjualan: " + e.getMessage());
        } finally {
            try { if (cstmt != null) cstmt.close(); } catch (SQLException e) {}
        }
    }
    
    public void insertDetailPenjualan(DetailPenjualan detail) throws Exception {
        String sql = "INSERT INTO detail_penjualan (penjualan_id, barang_id, qty, harga, subtotal) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = Koneksi.getConnection();
            if (conn == null) throw new Exception("Koneksi database gagal!");
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, detail.getPenjualanId());
            pstmt.setInt(2, detail.getBarangId());
            pstmt.setInt(3, detail.getQty());
            pstmt.setDouble(4, detail.getHarga());
            pstmt.setDouble(5, detail.getSubtotal());
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal insert detail penjualan: " + e.getMessage());
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        }
    }
    
    public List<Penjualan> findLaporan(String tanggalMulai, String tanggalSelesai) throws Exception {
        List<Penjualan> list = new ArrayList<>();
        String sql = "SELECT * FROM v_laporan_penjualan WHERE tanggal BETWEEN ? AND ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = Koneksi.getConnection();
            if (conn == null) throw new Exception("Koneksi database gagal!");
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, tanggalMulai);
            pstmt.setString(2, tanggalSelesai);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Penjualan penjualan = new Penjualan();
                penjualan.setId(rs.getInt("id"));
                penjualan.setNoTransaksi(rs.getString("no_transaksi"));
                penjualan.setTanggal(rs.getDate("tanggal"));
                penjualan.setTotal(rs.getDouble("total"));
                list.add(penjualan);
            }
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal mengambil laporan: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        }
        return list;
    }
    
    public double getTotalPenjualan(String tanggalMulai, String tanggalSelesai) throws Exception {
        String sql = "SELECT fn_total_penjualan(?, ?) as total";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = Koneksi.getConnection();
            if (conn == null) throw new Exception("Koneksi database gagal!");
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, tanggalMulai);
            pstmt.setString(2, tanggalSelesai);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException e) {
            Koneksi.closeConnection();
            throw new Exception("Gagal menghitung total: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        }
        return 0;
    }
}