package com.ayush;

import java.awt.*;
import java.awt.event.*;

public class DashboardPage extends Frame implements ActionListener {

    private Label welcomeLabel, userInfoLabel;
    private Button logoutButton;
    private User currentUser;

    public DashboardPage(User user) {
        this.currentUser = user;

        // Frame settings
        setTitle("Dashboard");
        setSize(500, 350);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);

        // Welcome message
        welcomeLabel = new Label("Welcome to Dashboard!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 28));
        welcomeLabel.setBounds(80, 50, 350, 40);
        add(welcomeLabel);

        // User info
        userInfoLabel = new Label("Logged in as: " + user.getUsername() + " (" + user.getEmail() + ")");
        userInfoLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        userInfoLabel.setBounds(50, 120, 400, 30);
        add(userInfoLabel);

        // Success message
        Label successLabel = new Label("You have successfully logged in!");
        successLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        successLabel.setForeground(new Color(46, 125, 50));
        successLabel.setBounds(100, 160, 300, 25);
        add(successLabel);

        // Logout button
        logoutButton = new Button("Logout");
        logoutButton.setBounds(175, 220, 150, 40);
        logoutButton.setBackground(new Color(211, 47, 47));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 14));
        logoutButton.addActionListener(this);
        add(logoutButton);

        // Window closing event
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == logoutButton) {
            handleLogout();
        }
    }

    private void handleLogout() {
        dispose(); // Close dashboard
        new LoginPage(); // Open login page
    }
}
