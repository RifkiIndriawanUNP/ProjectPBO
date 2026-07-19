// src/entity/Penjualan.java
package entity;

import java.util.Date;

public class Penjualan {
    private int id;
    private String noTransaksi;
    private Date tanggal;
    private int pelangganId;
    private double total;
    private int userId;
    
    public Penjualan() {}
    
    public Penjualan(int id, String noTransaksi, Date tanggal, int pelangganId, double total, int userId) {
        this.id = id;
        this.noTransaksi = noTransaksi;
        this.tanggal = tanggal;
        this.pelangganId = pelangganId;
        this.total = total;
        this.userId = userId;
    }
    
    // Getter dan Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getNoTransaksi() { return noTransaksi; }
    public void setNoTransaksi(String noTransaksi) { this.noTransaksi = noTransaksi; }
    
    public Date getTanggal() { return tanggal; }
    public void setTanggal(Date tanggal) { this.tanggal = tanggal; }
    
    public int getPelangganId() { return pelangganId; }
    public void setPelangganId(int pelangganId) { this.pelangganId = pelangganId; }
    
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
}