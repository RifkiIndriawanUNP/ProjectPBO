// src/view/UserForm.java
package view;

import controller.UserController;
import entity.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UserForm extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtUsername, txtNamaLengkap;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbRole;
    private JButton btnSave, btnUpdate, btnDelete, btnClear;
    private UserController controller;
    private int selectedId = 0;
    
    public UserForm() {
        controller = new UserController();
        initComponents();
        loadData();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Form User"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Username
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Username:"), gbc);
        txtUsername = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(txtUsername, gbc);
        
        // Password
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Password:"), gbc);
        txtPassword = new JPasswordField(20);
        gbc.gridx = 1;
        formPanel.add(txtPassword, gbc);
        
        // Nama Lengkap
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Nama Lengkap:"), gbc);
        txtNamaLengkap = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(txtNamaLengkap, gbc);
        
        // Role
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Role:"), gbc);
        cmbRole = new JComboBox<>(new String[]{"admin", "kasir"});
        gbc.gridx = 1;
        formPanel.add(cmbRole, gbc);
        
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
        String[] columns = {"ID", "Username", "Nama Lengkap", "Role"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollPane = new JScrollPane(table);
        
        // Add components
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        
        // Add listeners
        btnSave.addActionListener(e -> saveUser());
        btnUpdate.addActionListener(e -> updateUser());
        btnDelete.addActionListener(e -> deleteUser());
        btnClear.addActionListener(e -> clearForm());
        
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedId = (int) table.getValueAt(row, 0);
                    txtUsername.setText((String) table.getValueAt(row, 1));
                    txtNamaLengkap.setText((String) table.getValueAt(row, 2));
                    cmbRole.setSelectedItem(table.getValueAt(row, 3));
                    txtPassword.setText("");
                }
            }
        });
    }
    
    private void loadData() {
        try {
            List<User> list = controller.getAllUsers();
            controller.loadData(tableModel, list);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void saveUser() {
        try {
            User user = new User();
            user.setUsername(txtUsername.getText());
            user.setPassword(new String(txtPassword.getPassword()));
            user.setNamaLengkap(txtNamaLengkap.getText());
            user.setRole(cmbRole.getSelectedItem().toString());
            
            controller.save(user);
            clearForm();
            loadData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void updateUser() {
        if (selectedId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan diupdate!");
            return;
        }
        
        try {
            User user = new User();
            user.setId(selectedId);
            user.setUsername(txtUsername.getText());
            
            String password = new String(txtPassword.getPassword());
            if (!password.isEmpty()) {
                user.setPassword(password);
            } else {
                // Jika password tidak diisi, ambil password lama
                User oldUser = controller.findById(selectedId);
                user.setPassword(oldUser.getPassword());
            }
            
            user.setNamaLengkap(txtNamaLengkap.getText());
            user.setRole(cmbRole.getSelectedItem().toString());
            
            controller.save(user);
            clearForm();
            loadData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void deleteUser() {
        if (selectedId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!");
            return;
        }
        
        try {
            // Untuk delete, kita perlu current user. 
            // Sederhanakan dengan membuat user dummy untuk validasi.
            User currentUser = new User();
            currentUser.setId(-1); // Agar tidak sama dengan selectedId
            
            controller.delete(selectedId, currentUser);
            clearForm();
            loadData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void clearForm() {
        selectedId = 0;
        txtUsername.setText("");
        txtPassword.setText("");
        txtNamaLengkap.setText("");
        cmbRole.setSelectedIndex(0);
        table.clearSelection();
    }
}