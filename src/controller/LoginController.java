// src/controller/LoginController.java
package controller;

import dao.UserDAO;
import entity.User;
import view.Dashboard;
import view.LoginForm;

public class LoginController {
    private LoginForm loginForm;
    private UserDAO userDAO;
    
    public LoginController(LoginForm loginForm) {
        this.loginForm = loginForm;
        this.userDAO = new UserDAO();
    }
    
    public void login(String username, String password) {
        try {
            User user = userDAO.login(username, password);
            if (user != null) {
                loginForm.dispose();
                new Dashboard(user).setVisible(true);
            } else {
                throw new Exception("Username atau password salah!");
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(loginForm, 
                "Login gagal: " + e.getMessage(), 
                "Error", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
}