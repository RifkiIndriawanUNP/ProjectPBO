// src/view/PenjualanForm.java
package view;

import controller.PenjualanController;
import entity.*;
import java.awt.*;
import java.util.Date;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PenjualanForm extends JPanel {
    private JTable cartTable;
    private DefaultTableModel cartTableModel;
    private JTextField txtKodeBarang, txtQty, txtKodePelanggan, txtNamaPelanggan, txtTotal;
    private JLabel lblNamaBarang, lblHargaBarang, lblStokBarang;
    private JButton btnTambah, btnHapus, btnProses, btnBatal;
    private PenjualanController controller;
    private User currentUser;
    
    public PenjualanForm(User user) {
        this.currentUser = user;
        this.controller = new PenjualanController();
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Panel Utama
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        
        // Panel Kiri - Input Barang
        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.setBorder(BorderFactory.createTitledBorder("Input Barang"));
        
        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Kode Barang
        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(new JLabel("Kode Barang:"), gbc);
        txtKodeBarang = new JTextField(15);
        gbc.gridx = 1;
        inputPanel.add(txtKodeBarang, gbc);
        JButton btnCariBarang = new JButton("Cari");
        gbc.gridx = 2;
        inputPanel.add(btnCariBarang, gbc);
        
        // Info Barang
        gbc.gridx = 0; gbc.gridy = 1;
        inputPanel.add(new JLabel("Nama:"), gbc);
        lblNamaBarang = new JLabel("-");
        gbc.gridx = 1; gbc.gridwidth = 2;
        inputPanel.add(lblNamaBarang, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 1;
        inputPanel.add(new JLabel("Harga:"), gbc);
        lblHargaBarang = new JLabel("-");
        gbc.gridx = 1; gbc.gridwidth = 2;
        inputPanel.add(lblHargaBarang, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 1;
        inputPanel.add(new JLabel("Stok:"), gbc);
        lblStokBarang = new JLabel("-");
        gbc.gridx = 1; gbc.gridwidth = 2;
        inputPanel.add(lblStokBarang, gbc);
        
        // Qty dan Tombol Tambah
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 1;
        inputPanel.add(new JLabel("Qty:"), gbc);
        txtQty = new JTextField(5);
        gbc.gridx = 1;
        inputPanel.add(txtQty, gbc);
        btnTambah = new JButton("Tambah");
        gbc.gridx = 2;
        inputPanel.add(btnTambah, gbc);
        
        leftPanel.add(inputPanel, BorderLayout.NORTH);
        
        // Cart Table
        String[] columns = {"No", "Kode", "Nama Barang", "Harga", "Qty", "Subtotal"};
        cartTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        cartTable = new JTable(cartTableModel);
        cartTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollCart = new JScrollPane(cartTable);
        scrollCart.setBorder(BorderFactory.createTitledBorder("Keranjang Belanja"));
        
        // Panel Kanan - Data Pelanggan dan Total
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        
        // Panel Pelanggan
        JPanel pelangganPanel = new JPanel(new GridBagLayout());
        pelangganPanel.setBorder(BorderFactory.createTitledBorder("Data Pelanggan"));
        
        gbc.gridx = 0; gbc.gridy = 0;
        pelangganPanel.add(new JLabel("Kode:"), gbc);
        txtKodePelanggan = new JTextField(10);
        gbc.gridx = 1;
        pelangganPanel.add(txtKodePelanggan, gbc);
        JButton btnCariPelanggan = new JButton("Cari");
        gbc.gridx = 2;
        pelangganPanel.add(btnCariPelanggan, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        pelangganPanel.add(new JLabel("Nama:"), gbc);
        txtNamaPelanggan = new JTextField(20);
        txtNamaPelanggan.setEditable(false);
        gbc.gridx = 1; gbc.gridwidth = 2;
        pelangganPanel.add(txtNamaPelanggan, gbc);
        
        rightPanel.add(pelangganPanel, BorderLayout.NORTH);
        
        // Panel Total
        JPanel totalPanel = new JPanel(new GridBagLayout());
        totalPanel.setBorder(BorderFactory.createTitledBorder("Total"));
        
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 1;
        totalPanel.add(new JLabel("Total Bayar:"), gbc);
        txtTotal = new JTextField(15);
        txtTotal.setEditable(false);
        txtTotal.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 1;
        totalPanel.add(txtTotal, gbc);
        
        rightPanel.add(totalPanel, BorderLayout.CENTER);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnProses = new JButton("Proses Pembayaran");
        btnBatal = new JButton("Batal");
        btnHapus = new JButton("Hapus Item");
        
        buttonPanel.add(btnHapus);
        buttonPanel.add(btnBatal);
        buttonPanel.add(btnProses);
        
        rightPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Split Panel
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, 
            new JScrollPane(cartTable), rightPanel);
        splitPane.setDividerLocation(500);
        
        add(leftPanel, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
        
        // Event Listeners
        btnCariBarang.addActionListener(e -> cariBarang());
        btnTambah.addActionListener(e -> tambahKeCart());
        btnHapus.addActionListener(e -> hapusDariCart());
        btnProses.addActionListener(e -> prosesPembayaran());
        btnBatal.addActionListener(e -> batalTransaksi());
        btnCariPelanggan.addActionListener(e -> cariPelanggan());
        
        txtKodeBarang.addActionListener(e -> cariBarang());
    }
    
    private void cariBarang() {
        try {
            String kode = txtKodeBarang.getText();
            if (kode.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Masukkan kode barang!");
                return;
            }
            
            Barang barang = controller.findBarangByKode(kode);
            lblNamaBarang.setText(barang.getNama());
            lblHargaBarang.setText(barang.getHarga() + "");
            lblStokBarang.setText(barang.getStok() + "");
            txtQty.requestFocus();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            clearBarangInfo();
        }
    }
    
    private void tambahKeCart() {
        try {
            String kode = txtKodeBarang.getText();
            if (kode.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Cari barang terlebih dahulu!");
                return;
            }
            
            int qty = Integer.parseInt(txtQty.getText());
            if (qty <= 0) {
                JOptionPane.showMessageDialog(this, "Qty harus lebih dari 0!");
                return;
            }
            
            Barang barang = controller.findBarangByKode(kode);
            controller.addToCart(barang.getId(), qty);
            refreshCart();
            clearBarangInfo();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Qty harus berupa angka!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
    
    private void hapusDariCart() {
        int selectedRow = cartTable.getSelectedRow();
        if (selectedRow >= 0) {
            controller.removeFromCart(selectedRow);
            refreshCart();
        } else {
            JOptionPane.showMessageDialog(this, "Pilih item yang akan dihapus!");
        }
    }
    
    private void refreshCart() {
        try {
            controller.loadCartTable(cartTableModel);
            txtTotal.setText(String.format("%.2f", controller.getTotal()));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void cariPelanggan() {
        try {
            String kode = txtKodePelanggan.getText();
            if (kode.isEmpty()) {
                txtNamaPelanggan.setText("Umum");
                return;
            }
            
            Pelanggan pelanggan = controller.findPelangganByKode(kode);
            if (pelanggan != null) {
                txtNamaPelanggan.setText(pelanggan.getNama());
            } else {
                txtNamaPelanggan.setText("Umum");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            txtNamaPelanggan.setText("Umum");
        }
    }
    
    private void prosesPembayaran() {
        try {
            if (controller.getCartItems().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Keranjang belanja kosong!");
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Total pembayaran: " + txtTotal.getText() + "\nLanjutkan pembayaran?", 
                "Konfirmasi", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            
            Penjualan penjualan = new Penjualan();
            penjualan.setTanggal(new Date());
            
            String kodePelanggan = txtKodePelanggan.getText();
            if (!kodePelanggan.isEmpty()) {
                Pelanggan pelanggan = controller.findPelangganByKode(kodePelanggan);
                if (pelanggan != null) {
                    penjualan.setPelangganId(pelanggan.getId());
                }
            }
            
            int penjualanId = controller.savePenjualan(penjualan, currentUser);
            
            JOptionPane.showMessageDialog(this, 
                "Pembayaran berhasil!\nNo Transaksi: " + penjualan.getNoTransaksi());
            
            batalTransaksi();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void batalTransaksi() {
        controller.clearCart();
        clearBarangInfo();
        txtKodePelanggan.setText("");
        txtNamaPelanggan.setText("");
        txtTotal.setText("");
        refreshCart();
    }
    
    private void clearBarangInfo() {
        txtKodeBarang.setText("");
        txtQty.setText("");
        lblNamaBarang.setText("-");
        lblHargaBarang.setText("-");
        lblStokBarang.setText("-");
        txtKodeBarang.requestFocus();
    }
}