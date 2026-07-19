// src/view/BarangForm.java
package view;

import controller.BarangController;
import entity.Barang;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class BarangForm extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtKode, txtNama, txtHarga, txtStok, txtSearch;
    private JButton btnSave, btnUpdate, btnDelete, btnClear, btnSearch;
    private BarangController controller;
    private int selectedId = 0;
    
    public BarangForm() {
        controller = new BarangController();
        initComponents();
        loadData();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Cari:"));
        txtSearch = new JTextField(20);
        btnSearch = new JButton("Cari");
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Form Barang"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Kode:"), gbc);
        txtKode = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(txtKode, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Nama:"), gbc);
        txtNama = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(txtNama, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Harga:"), gbc);
        txtHarga = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(txtHarga, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Stok:"), gbc);
        txtStok = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(txtStok, gbc);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnSave = new JButton("Simpan");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Hapus");
        btnClear = new JButton("Clear");
        
        buttonPanel.add(btnSave);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);
        
        // Table
        String[] columns = {"ID", "Kode", "Nama", "Harga", "Stok"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        
        // Add components
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(searchPanel, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        
        // Add listeners
        btnSave.addActionListener(e -> saveBarang());
        btnUpdate.addActionListener(e -> updateBarang());
        btnDelete.addActionListener(e -> deleteBarang());
        btnClear.addActionListener(e -> clearForm());
        btnSearch.addActionListener(e -> searchBarang());
        
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedId = (int) table.getValueAt(row, 0);
                    txtKode.setText((String) table.getValueAt(row, 1));
                    txtNama.setText((String) table.getValueAt(row, 2));
                    txtHarga.setText(String.valueOf(table.getValueAt(row, 3)));
                    txtStok.setText(String.valueOf(table.getValueAt(row, 4)));
                }
            }
        });
    }
    
    private void loadData() {
        try {
            List<Barang> list = controller.getAllBarang();
            controller.loadData(tableModel, list);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void searchBarang() {
        try {
            List<Barang> list = controller.searchBarang(txtSearch.getText());
            controller.loadData(tableModel, list);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void saveBarang() {
        try {
            Barang barang = new Barang();
            barang.setKode(txtKode.getText());
            barang.setNama(txtNama.getText());
            barang.setHarga(Double.parseDouble(txtHarga.getText()));
            barang.setStok(Integer.parseInt(txtStok.getText()));
            
            controller.save(barang);
            clearForm();
            loadData();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga dan Stok harus berupa angka!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void updateBarang() {
        if (selectedId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan diupdate!");
            return;
        }
        
        try {
            Barang barang = new Barang();
            barang.setId(selectedId);
            barang.setKode(txtKode.getText());
            barang.setNama(txtNama.getText());
            barang.setHarga(Double.parseDouble(txtHarga.getText()));
            barang.setStok(Integer.parseInt(txtStok.getText()));
            
            controller.save(barang);
            clearForm();
            loadData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void deleteBarang() {
        if (selectedId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!");
            return;
        }
        
        try {
            controller.delete(selectedId);
            clearForm();
            loadData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void clearForm() {
        selectedId = 0;
        txtKode.setText("");
        txtNama.setText("");
        txtHarga.setText("");
        txtStok.setText("");
        table.clearSelection();
    }
}