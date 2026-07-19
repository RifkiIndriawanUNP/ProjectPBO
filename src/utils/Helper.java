// src/utils/Helper.java
package utils;

import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;

public class Helper {
    
    public static String formatRupiah(double amount) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        return formatter.format(amount);
    }
    
    public static void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(null, message, title, messageType);
    }
    
    public static boolean showConfirm(String message, String title) {
        int result = JOptionPane.showConfirmDialog(null, message, title, JOptionPane.YES_NO_OPTION);
        return result == JOptionPane.YES_OPTION;
    }
    
    public static String generateNoTransaksi() {
        return "TRX" + System.currentTimeMillis();
    }
}