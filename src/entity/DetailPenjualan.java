// src/entity/DetailPenjualan.java
package entity;

public class DetailPenjualan {
    private int id;
    private int penjualanId;
    private int barangId;
    private int qty;
    private double harga;
    private double subtotal;
    
    public DetailPenjualan() {}
    
    public DetailPenjualan(int id, int penjualanId, int barangId, int qty, double harga, double subtotal) {
        this.id = id;
        this.penjualanId = penjualanId;
        this.barangId = barangId;
        this.qty = qty;
        this.harga = harga;
        this.subtotal = subtotal;
    }
    
    // Getter dan Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getPenjualanId() { return penjualanId; }
    public void setPenjualanId(int penjualanId) { this.penjualanId = penjualanId; }
    
    public int getBarangId() { return barangId; }
    public void setBarangId(int barangId) { this.barangId = barangId; }
    
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    
    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
    
    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }
}