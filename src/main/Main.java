// src/main/Main.java
package main;

import database.Koneksi;
import javax.swing.*;
import view.LoginForm;

public class Main {
    public static void main(String[] args) {
        // Tambahkan shutdown hook
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Menutup aplikasi...");
            Koneksi.closeConnection();
        }));
        
        SwingUtilities.invokeLater(() -> {
            try {
                // Set Look and Feel
                for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                    if ("Nimbus".equals(info.getName())) {
                        UIManager.setLookAndFeel(info.getClassName());
                        break;
                    }
                }
            } catch (Exception e) {
                // Gunakan default
            }
            
            // Test koneksi
            System.out.println("Testing koneksi database...");
            if (Koneksi.testConnection()) {
                System.out.println("Koneksi OK, membuka form login...");
                new LoginForm().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null,
                    "GAGAL TERHUBUNG KE DATABASE!\n\n" +
                    "Pastikan:\n" +
                    "1. MySQL Server sudah berjalan\n" +
                    "2. Database 'db_penjualan' sudah dibuat\n" +
                    "3. Username dan password benar\n\n" +
                    "Cek konfigurasi di database/Koneksi.java",
                    "Error Koneksi Database",
                    JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
}