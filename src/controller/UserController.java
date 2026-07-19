// src/controller/UserController.java
package controller;

import dao.UserDAO;
import entity.User;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class UserController {
    private UserDAO userDAO;
    
    public UserController() {
        this.userDAO = new UserDAO();
    }
    
    public void loadData(DefaultTableModel model, List<User> list) {
        model.setRowCount(0);
        for (User user : list) {
            model.addRow(new Object[]{
                user.getId(),
                user.getUsername(),
                user.getNamaLengkap(),
                user.getRole()
            });
        }
    }
    
    public List<User> getAllUsers() throws Exception {
        return userDAO.findAll();
    }
    
    public void save(User user) throws Exception {
        // Validasi
        if (user.getUsername().isEmpty() || user.getPassword().isEmpty() || 
            user.getNamaLengkap().isEmpty()) {
            throw new Exception("Semua field harus diisi!");
        }
        
        if (user.getId() == 0) {
            userDAO.insert(user);
            JOptionPane.showMessageDialog(null, "Data user berhasil disimpan!");
        } else {
            userDAO.update(user);
            JOptionPane.showMessageDialog(null, "Data user berhasil diupdate!");
        }
    }
    
    public void delete(int id, User currentUser) throws Exception {
        if (id == currentUser.getId()) {
            throw new Exception("Anda tidak dapat menghapus akun sendiri!");
        }
        
        int confirm = JOptionPane.showConfirmDialog(null, 
            "Apakah Anda yakin ingin menghapus user ini?", 
            "Konfirmasi", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            userDAO.delete(id);
            JOptionPane.showMessageDialog(null, "Data user berhasil dihapus!");
        }
    }
    
    public User findById(int id) throws Exception {
        return userDAO.findById(id);
    }
}