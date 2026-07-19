// src/view/MainMenu.java
package view;

import entity.User;
import java.awt.*;
import javax.swing.*;

public class MainMenu extends JPanel {
    private User user;
    
    public MainMenu(User user) {
        this.user = user;
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(800, 100));
        
        JLabel lblWelcome = new JLabel("Selamat Datang di Aplikasi Penjualan");
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 24));
        lblWelcome.setForeground(Color.WHITE);
        headerPanel.add(lblWelcome);
        
        // Info Panel
        JPanel infoPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblUser = new JLabel("User: " + user.getNamaLengkap());
        lblUser.setFont(new Font("Arial", Font.PLAIN, 16));
        
        JLabel lblRole = new JLabel("Role: " + user.getRole().toUpperCase());
        lblRole.setFont(new Font("Arial", Font.PLAIN, 16));
        
        JLabel lblTime = new JLabel("Login Time: " + new java.util.Date());
        lblTime.setFont(new Font("Arial", Font.PLAIN, 16));
        
        infoPanel.add(lblUser);
        infoPanel.add(lblRole);
        infoPanel.add(lblTime);
        
        // Menu Panel
        JPanel menuPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 50, 50));
        
        menuPanel.add(createMenuButton("Data Barang", "barang.png"));
        menuPanel.add(createMenuButton("Data Pelanggan", "pelanggan.png"));
        if (user.getRole().equals("admin")) {
            menuPanel.add(createMenuButton("Data User", "user.png"));
        }
        menuPanel.add(createMenuButton("Transaksi", "transaksi.png"));
        menuPanel.add(createMenuButton("Laporan", "laporan.png"));
        
        // Center Panel
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(infoPanel, BorderLayout.NORTH);
        centerPanel.add(menuPanel, BorderLayout.CENTER);
        
        add(headerPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }
    
    private JButton createMenuButton(String title, String iconName) {
        JButton button = new JButton(title);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(150, 100));
        
        button.addActionListener(e -> {
            Container parent = getParent();
            if (parent != null && parent.getLayout() instanceof CardLayout) {
                CardLayout cl = (CardLayout) parent.getLayout();
                String panelName = title.toLowerCase().replace(" ", "");
                if (panelName.contains("data")) {
                    panelName = panelName.replace("data", "");
                }
                cl.show(parent, panelName);
            }
        });
        
        return button;
    }
}