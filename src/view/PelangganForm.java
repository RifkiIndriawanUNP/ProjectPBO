// src/view/PelangganForm.java
package view;

import controller.PelangganController;
import entity.Pelanggan;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PelangganForm extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtKode, txtNama, txtTelepon, txtSearch;
    private JTextArea txtAlamat;
    private JButton btnSave, btnUpdate, btnDelete, btnClear, btnSearch, btnGenerateKode;
    private PelangganController controller;
    private int selectedId = 0;
    
    public PelangganForm() {
        controller = new PelangganController();
        initComponents();
        loadData();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Cari Pelanggan:"));
        txtSearch = new JTextField(20);
        btnSearch = new JButton("Cari");
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Form Pelanggan"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Kode
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Kode:"), gbc);
        txtKode = new JTextField(10);
        gbc.gridx = 1;
        formPanel.add(txtKode, gbc);
        btnGenerateKode = new JButton("Generate");
        gbc.gridx = 2;
        formPanel.add(btnGenerateKode, gbc);
        
        // Nama
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Nama:"), gbc);
        txtNama = new JTextField(30);
        gbc.gridx = 1; gbc.gridwidth = 2;
        formPanel.add(txtNama, gbc);
        
        // Alamat
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Alamat:"), gbc);
        txtAlamat = new JTextArea(3, 30);
        JScrollPane scrollAlamat = new JScrollPane(txtAlamat);
        gbc.gridx = 1; gbc.gridwidth = 2;
        formPanel.add(scrollAlamat, gbc);
        
        // Telepon
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Telepon:"), gbc);
        txtTelepon = new JTextField(15);
        gbc.gridx = 1; gbc.gridwidth = 2;
        formPanel.add(txtTelepon, gbc);
        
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
        String[] columns = {"ID", "Kode", "Nama", "Alamat", "Telepon"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollTable = new JScrollPane(table);
        
        // Add components
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(searchPanel, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollTable, BorderLayout.CENTER);
        
        // Add listeners
        btnGenerateKode.addActionListener(e -> generateKode());
        btnSave.addActionListener(e -> savePelanggan());
        btnUpdate.addActionListener(e -> updatePelanggan());
        btnDelete.addActionListener(e -> deletePelanggan());
        btnClear.addActionListener(e -> clearForm());
        btnSearch.addActionListener(e -> searchPelanggan());
        
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedId = (int) table.getValueAt(row, 0);
                    txtKode.setText((String) table.getValueAt(row, 1));
                    txtNama.setText((String) table.getValueAt(row, 2));
                    txtAlamat.setText((String) table.getValueAt(row, 3));
                    txtTelepon.setText((String) table.getValueAt(row, 4));
                }
            }
        });
    }
    
    private void generateKode() {
        try {
            String kode = controller.generateKodePelanggan();
            txtKode.setText(kode);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void loadData() {
        try {
            List<Pelanggan> list = controller.getAllPelanggan();
            controller.loadData(tableModel, list);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void searchPelanggan() {
        try {
            List<Pelanggan> list = controller.searchPelanggan(txtSearch.getText());
            controller.loadData(tableModel, list);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void savePelanggan() {
        try {
            Pelanggan pelanggan = new Pelanggan();
            pelanggan.setKode(txtKode.getText());
            pelanggan.setNama(txtNama.getText());
            pelanggan.setAlamat(txtAlamat.getText());
            pelanggan.setTelepon(txtTelepon.getText());
            
            controller.save(pelanggan);
            clearForm();
            loadData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void updatePelanggan() {
        if (selectedId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan diupdate!");
            return;
        }
        
        try {
            Pelanggan pelanggan = new Pelanggan();
            pelanggan.setId(selectedId);
            pelanggan.setKode(txtKode.getText());
            pelanggan.setNama(txtNama.getText());
            pelanggan.setAlamat(txtAlamat.getText());
            pelanggan.setTelepon(txtTelepon.getText());
            
            controller.save(pelanggan);
            clearForm();
            loadData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void deletePelanggan() {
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
        txtAlamat.setText("");
        txtTelepon.setText("");
        table.clearSelection();
    }
}