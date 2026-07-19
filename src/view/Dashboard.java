// src/view/Dashboard.java
package view;

import entity.User;
import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {
    private User user;
    private JPanel mainPanel;
    private CardLayout cardLayout;
    
    public Dashboard(User user) {
        this.user = user;
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Dashboard - Aplikasi Penjualan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        
        JMenu menuMaster = new JMenu("Master Data");
        JMenuItem menuBarang = new JMenuItem("Data Barang");
        JMenuItem menuPelanggan = new JMenuItem("Data Pelanggan");
        JMenuItem menuUser = new JMenuItem("Data User");
        
        menuBarang.addActionListener(e -> showPanel("barang"));
        menuPelanggan.addActionListener(e -> showPanel("pelanggan"));
        menuUser.addActionListener(e -> showPanel("user"));
        
        menuMaster.add(menuBarang);
        menuMaster.add(menuPelanggan);
        if (user.getRole().equals("admin")) {
            menuMaster.add(menuUser);
        }
        
        JMenu menuTransaksi = new JMenu("Transaksi");
        JMenuItem menuPenjualan = new JMenuItem("Penjualan");
        menuPenjualan.addActionListener(e -> showPanel("penjualan"));
        menuTransaksi.add(menuPenjualan);
        
        JMenu menuLaporan = new JMenu("Laporan");
        JMenuItem menuLaporanPenjualan = new JMenuItem("Laporan Penjualan");
        menuLaporanPenjualan.addActionListener(e -> showPanel("laporan"));
        menuLaporan.add(menuLaporanPenjualan);
        
        JMenu menuLogout = new JMenu("Logout");
        JMenuItem menuKeluar = new JMenuItem("Keluar");
        menuKeluar.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });
        menuLogout.add(menuKeluar);
        
        menuBar.add(menuMaster);
        menuBar.add(menuTransaksi);
        menuBar.add(menuLaporan);
        menuBar.add(menuLogout);
        
        setJMenuBar(menuBar);
        
        // Main Panel with CardLayout
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        mainPanel.add(new MainMenu(user), "main");
        mainPanel.add(new BarangForm(), "barang");
        mainPanel.add(new PelangganForm(), "pelanggan");
        mainPanel.add(new UserForm(), "user");
        mainPanel.add(new PenjualanForm(user), "penjualan");
        mainPanel.add(new LaporanForm(), "laporan");
        
        add(mainPanel);
        showPanel("main");
    }
    
    private void showPanel(String panelName) {
        cardLayout.show(mainPanel, panelName);
    }
}