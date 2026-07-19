    // src/view/LaporanForm.java
    package view;

    import controller.PenjualanController;
    import java.awt.*;
    import java.text.SimpleDateFormat;
    import java.util.Date;
    import javax.swing.*;
    import javax.swing.table.DefaultTableModel;

    public class LaporanForm extends JPanel {
        private JTable laporanTable;
        private DefaultTableModel tableModel;
        private JTextField txtTanggalMulai, txtTanggalSelesai, txtTotalPenjualan;
        private JButton btnTampilkan, btnCetak;
        private PenjualanController controller;
        
        public LaporanForm() {
            controller = new PenjualanController();
            initComponents();
        }
        
        private void initComponents() {
            setLayout(new BorderLayout(10, 10));
            
            // Filter Panel
            JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            filterPanel.setBorder(BorderFactory.createTitledBorder("Filter Laporan"));
            
            filterPanel.add(new JLabel("Tanggal Mulai:"));
            txtTanggalMulai = new JTextField(10);
            filterPanel.add(txtTanggalMulai);
            
            filterPanel.add(new JLabel("Tanggal Selesai:"));
            txtTanggalSelesai = new JTextField(10);
            filterPanel.add(txtTanggalSelesai);
            
            btnTampilkan = new JButton("Tampilkan");
            filterPanel.add(btnTampilkan);
            
            // Set default date (hari ini)
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String today = sdf.format(new Date());
            txtTanggalMulai.setText(today);
            txtTanggalSelesai.setText(today);
            
            // Table
            String[] columns = {"ID", "No Transaksi", "Tanggal", "Total"};
            tableModel = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            laporanTable = new JTable(tableModel);
            laporanTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
            JScrollPane scrollPane = new JScrollPane(laporanTable);
            scrollPane.setBorder(BorderFactory.createTitledBorder("Detail Laporan"));
            
            // Total Panel
            JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            totalPanel.setBorder(BorderFactory.createTitledBorder("Total Penjualan"));
            totalPanel.add(new JLabel("Total Keseluruhan:"));
            txtTotalPenjualan = new JTextField(15);
            txtTotalPenjualan.setEditable(false);
            txtTotalPenjualan.setFont(new Font("Arial", Font.BOLD, 14));
            totalPanel.add(txtTotalPenjualan);
            
            // Button Panel
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            btnCetak = new JButton("Cetak Laporan");
            buttonPanel.add(btnCetak);
            
            // Bottom Panel
            JPanel bottomPanel = new JPanel(new BorderLayout());
            bottomPanel.add(totalPanel, BorderLayout.CENTER);
            bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
            
            // Add components
            add(filterPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
            add(bottomPanel, BorderLayout.SOUTH);
            
            // Event Listeners
            btnTampilkan.addActionListener(e -> loadLaporan());
            btnCetak.addActionListener(e -> cetakLaporan());
        }
                
        private void loadLaporan() {
            try {
                String tglMulai = txtTanggalMulai.getText().trim();
                String tglSelesai = txtTanggalSelesai.getText().trim();

                if (tglMulai.isEmpty() || tglSelesai.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Tanggal harus diisi!");
                    return;
                }

                // Bersihkan tabel
                tableModel.setRowCount(0);

                // Ambil data
                controller.loadLaporanTable(tableModel, tglMulai, tglSelesai);

                // Ambil langsung nilai total dari tabel
                if (tableModel.getRowCount() > 0) {
                    Object total = tableModel.getValueAt(tableModel.getRowCount() - 1, 3);
                    txtTotalPenjualan.setText("Rp " + total.toString());
                } else {
                    txtTotalPenjualan.setText("Rp 0");
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
        }
        private void cetakLaporan() {
            try {
                if (tableModel.getRowCount() == 0) {
                    JOptionPane.showMessageDialog(this, "Tidak ada data untuk dicetak!");
                    return;
                }
                
                // ============ HITUNG TOTAL DARI TABLE MODEL ============
                double totalKeseluruhan = 0;
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    Object nilai = tableModel.getValueAt(i, 3); // Kolom index 3 = Double total
                    if (nilai != null) {
                        if (nilai instanceof Double) {
                            totalKeseluruhan += (Double) nilai;
                        } else if (nilai instanceof Number) {
                            totalKeseluruhan += ((Number) nilai).doubleValue();
                        } else {
                            // Coba parse string
                            String str = nilai.toString().replaceAll("[^0-9.]", "");
                            if (!str.isEmpty()) {
                                totalKeseluruhan += Double.parseDouble(str);
                            }
                        }
                    }
                }
                
                // ============ BIKIN FORMAT RUPIAH MANUAL ============
                String totalFormatted = "Rp " + String.format("%,.2f", totalKeseluruhan);
                
                // ============ BIKIN LAPORAN ============
                StringBuilder report = new StringBuilder();
                report.append("========================================\n");
                report.append("         LAPORAN PENJUALAN              \n");
                report.append("========================================\n");
                report.append("Periode: ").append(txtTanggalMulai.getText())
                    .append(" s/d ").append(txtTanggalSelesai.getText()).append("\n");
                report.append("========================================\n\n");
                
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    report.append("No: ").append(i + 1).append("\n");
                    report.append("No Transaksi: ").append(tableModel.getValueAt(i, 1)).append("\n");
                    report.append("Tanggal: ").append(tableModel.getValueAt(i, 2)).append("\n");
                    
                    // Format per transaksi juga
                    Object nilaiTransaksi = tableModel.getValueAt(i, 3);
                    double totalTransaksi = 0;
                    if (nilaiTransaksi instanceof Number) {
                        totalTransaksi = ((Number) nilaiTransaksi).doubleValue();
                    }
                    String totalTransaksiFormatted = "Rp " + String.format("%,.2f", totalTransaksi);
                    report.append("Total: ").append(totalTransaksiFormatted).append("\n");
                    report.append("----------------------------------------\n");
                }
                
                report.append("\nTotal Keseluruhan: ").append(totalFormatted);
                
                // ============ TAMPILKAN ============
                JTextArea textArea = new JTextArea(report.toString());
                textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
                JScrollPane scrollPane = new JScrollPane(textArea);
                scrollPane.setPreferredSize(new Dimension(500, 600));
                
                JOptionPane.showMessageDialog(this, scrollPane, "Preview Laporan", JOptionPane.INFORMATION_MESSAGE);
                
                // ============ DEBUG - PRINT KE CONSOLE ============
                System.out.println("=== DEBUG CETAK ===");
                System.out.println("Jumlah baris table: " + tableModel.getRowCount());
                System.out.println("Total keseluruhan: " + totalKeseluruhan);
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    System.out.println("Baris " + i + ": " + tableModel.getValueAt(i, 3));
                }
                System.out.println("===================");
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }