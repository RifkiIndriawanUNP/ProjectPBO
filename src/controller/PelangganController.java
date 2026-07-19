// src/controller/PelangganController.java
package controller;

import dao.PelangganDAO;
import entity.Pelanggan;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PelangganController {
    private PelangganDAO pelangganDAO;
    
    public PelangganController() {
        this.pelangganDAO = new PelangganDAO();
    }
    
    public void loadData(DefaultTableModel model, List<Pelanggan> list) {
        model.setRowCount(0);
        for (Pelanggan pelanggan : list) {
            model.addRow(new Object[]{
                pelanggan.getId(),
                pelanggan.getKode(),
                pelanggan.getNama(),
                pelanggan.getAlamat(),
                pelanggan.getTelepon()
            });
        }
    }
    
    public List<Pelanggan> getAllPelanggan() throws Exception {
        return pelangganDAO.findAll();
    }
    
    public List<Pelanggan> searchPelanggan(String keyword) throws Exception {
        return pelangganDAO.search(keyword);
    }
    
    public Pelanggan findById(int id) throws Exception {
        return pelangganDAO.findById(id);
    }
    
    public void save(Pelanggan pelanggan) throws Exception {
        // Validasi
        if (pelanggan.getKode().isEmpty() || pelanggan.getNama().isEmpty()) {
            throw new Exception("Kode dan Nama pelanggan harus diisi!");
        }
        
        if (pelanggan.getId() == 0) {
            pelangganDAO.insert(pelanggan);
            JOptionPane.showMessageDialog(null, "Data pelanggan berhasil disimpan!");
        } else {
            pelangganDAO.update(pelanggan);
            JOptionPane.showMessageDialog(null, "Data pelanggan berhasil diupdate!");
        }
    }
    
    public void delete(int id) throws Exception {
        int confirm = JOptionPane.showConfirmDialog(null, 
            "Apakah Anda yakin ingin menghapus data ini?", 
            "Konfirmasi", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            pelangganDAO.delete(id);
            JOptionPane.showMessageDialog(null, "Data pelanggan berhasil dihapus!");
        }
    }
    
    public String generateKodePelanggan() throws Exception {
        List<Pelanggan> list = pelangganDAO.findAll();
        int nextNumber = list.size() + 1;
        return String.format("PLG%03d", nextNumber);
    }
}