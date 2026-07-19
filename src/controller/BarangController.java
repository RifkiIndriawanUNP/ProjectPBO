package controller;

import dao.BarangDAO;
import entity.Barang;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class BarangController {
    private BarangDAO barangDAO;
    
    public BarangController() {
        this.barangDAO = new BarangDAO();
    }
    
    public void loadData(DefaultTableModel model, List<Barang> list) {
        model.setRowCount(0);
        for (Barang barang : list) {
            model.addRow(new Object[]{
                barang.getId(),
                barang.getKode(),
                barang.getNama(),
                barang.getHarga(),
                barang.getStok()
            });
        }
    }
    
    public List<Barang> getAllBarang() throws Exception {
        return barangDAO.findAll();
    }
    
    public List<Barang> searchBarang(String keyword) throws Exception {
        return barangDAO.search(keyword);
    }
    
    public void save(Barang barang) throws Exception {
        if (barang.getId() == 0) {
            barangDAO.insert(barang);
            JOptionPane.showMessageDialog(null, "Data barang berhasil disimpan!");
        } else {
            barangDAO.update(barang);
            JOptionPane.showMessageDialog(null, "Data barang berhasil diupdate!");
        }
    }
    
    public void delete(int id) throws Exception {
        int confirm = JOptionPane.showConfirmDialog(null, 
            "Apakah Anda yakin ingin menghapus data ini?", 
            "Konfirmasi", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            barangDAO.delete(id);
            JOptionPane.showMessageDialog(null, "Data barang berhasil dihapus!");
        }
    }
}