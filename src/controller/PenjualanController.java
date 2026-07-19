// src/controller/PenjualanController.java
package controller;

import dao.BarangDAO;
import dao.PelangganDAO;
import dao.PenjualanDAO;
import entity.Barang;
import entity.DetailPenjualan;
import entity.Pelanggan;
import entity.Penjualan;
import entity.User;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class PenjualanController {
    private PenjualanDAO penjualanDAO;
    private BarangDAO barangDAO;
    private PelangganDAO pelangganDAO;
    private List<DetailPenjualan> cartItems;
    
    public PenjualanController() {
        this.penjualanDAO = new PenjualanDAO();
        this.barangDAO = new BarangDAO();
        this.pelangganDAO = new PelangganDAO();
        this.cartItems = new ArrayList<>();
    }
    
    public void addToCart(int barangId, int qty) throws Exception {
        Barang barang = barangDAO.findById(barangId);
        if (barang == null) {
            throw new Exception("Barang tidak ditemukan!");
        }
        
        if (barang.getStok() < qty) {
            throw new Exception("Stok tidak mencukupi! Stok tersedia: " + barang.getStok());
        }
        
        // Cek apakah barang sudah ada di cart
        for (DetailPenjualan item : cartItems) {
            if (item.getBarangId() == barangId) {
                item.setQty(item.getQty() + qty);
                item.setSubtotal(item.getHarga() * item.getQty());
                return;
            }
        }
        
        DetailPenjualan detail = new DetailPenjualan();
        detail.setBarangId(barangId);
        detail.setHarga(barang.getHarga());
        detail.setQty(qty);
        detail.setSubtotal(barang.getHarga() * qty);
        cartItems.add(detail);
    }
    
    public void removeFromCart(int index) {
        if (index >= 0 && index < cartItems.size()) {
            cartItems.remove(index);
        }
    }
    
    public void clearCart() {
        cartItems.clear();
    }
    
    public List<DetailPenjualan> getCartItems() {
        return cartItems;
    }
    
    public double getTotal() {
        double total = 0;
        for (DetailPenjualan item : cartItems) {
            total += item.getSubtotal();
        }
        return total;
    }
    
    public void loadCartTable(DefaultTableModel model) throws Exception {
        model.setRowCount(0);
        for (int i = 0; i < cartItems.size(); i++) {
            DetailPenjualan item = cartItems.get(i);
            Barang barang = barangDAO.findById(item.getBarangId());
            model.addRow(new Object[]{
                i + 1,
                barang.getKode(),
                barang.getNama(),
                item.getHarga(),
                item.getQty(),
                item.getSubtotal()
            });
        }
    }
    
    public Barang findBarangByKode(String kode) throws Exception {
        List<Barang> list = barangDAO.findAll();
        for (Barang barang : list) {
            if (barang.getKode().equals(kode)) {
                return barang;
            }
        }
        throw new Exception("Barang dengan kode " + kode + " tidak ditemukan!");
    }
    
    public List<Pelanggan> getAllPelanggan() throws Exception {
        return pelangganDAO.findAll();
    }
    
    public Pelanggan findPelangganByKode(String kode) throws Exception {
        List<Pelanggan> list = pelangganDAO.findAll();
        for (Pelanggan pelanggan : list) {
            if (pelanggan.getKode().equals(kode)) {
                return pelanggan;
            }
        }
        return null; // Boleh null untuk pelanggan umum
    }
    
    public int savePenjualan(Penjualan penjualan, User user) throws Exception {
        // Validasi cart tidak kosong
        if (cartItems.isEmpty()) {
            throw new Exception("Keranjang belanja kosong! Tambahkan barang terlebih dahulu.");
        }
        
        // Generate nomor transaksi
        penjualan.setNoTransaksi(generateNoTransaksi());
        penjualan.setTanggal(new Date());
        penjualan.setTotal(getTotal());
        penjualan.setUserId(user.getId());
        
        // Insert penjualan menggunakan stored procedure
        int penjualanId = penjualanDAO.insertPenjualan(penjualan);
        
        // Insert detail penjualan
        for (DetailPenjualan item : cartItems) {
            item.setPenjualanId(penjualanId);
            penjualanDAO.insertDetailPenjualan(item);
        }
        
        // Clear cart setelah berhasil
        clearCart();
        
        return penjualanId;
    }
    
    private String generateNoTransaksi() {
        return "TRX" + System.currentTimeMillis() + (int)(Math.random() * 1000);
    }
    
    public List<Penjualan> getLaporan(String tglMulai, String tglSelesai) throws Exception {
        return penjualanDAO.findLaporan(tglMulai, tglSelesai);
    }
    
    public double getTotalPenjualan(String tglMulai, String tglSelesai) throws Exception {
        return penjualanDAO.getTotalPenjualan(tglMulai, tglSelesai);
    }
    
    public void loadLaporanTable(DefaultTableModel model, String tglMulai, String tglSelesai) throws Exception {
        List<Penjualan> list = getLaporan(tglMulai, tglSelesai);
        model.setRowCount(0);
        for (Penjualan p : list) {
            model.addRow(new Object[]{
                p.getId(),
                p.getNoTransaksi(),
                p.getTanggal(),
                p.getTotal()
            });
        }
    }
}