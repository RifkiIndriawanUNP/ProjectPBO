// src/controller/DashboardController.java
package controller;

import entity.User;
import view.Dashboard;

public class DashboardController {
    private Dashboard dashboard;
    private User user;
    
    public DashboardController(Dashboard dashboard, User user) {
        this.dashboard = dashboard;
        this.user = user;
    }
    
    public boolean isAdmin() {
        return user.getRole().equals("admin");
    }
    
    public String getWelcomeMessage() {
        return "Selamat Datang, " + user.getNamaLengkap() + " (" + user.getRole() + ")";
    }
    
    public User getCurrentUser() {
        return user;
    }
}