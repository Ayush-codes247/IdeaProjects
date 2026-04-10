package com.ayush;

import java.awt.*;
import java.awt.event.*;

public class LoginPage extends Frame implements ActionListener {

    // Components
    private Label titleLabel, usernameLabel, passwordLabel;
    private TextField usernameField, passwordField;
    private Button loginButton, clearButton, signUpButton;
    private Label messageLabel;

    private UserDAO userDAO;

    public LoginPage() {
        userDAO = new UserDAO();

        // Frame settings
        setTitle("User Login");
        setSize(400, 400);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);

        // Title
        titleLabel = new Label("Login to Your Account");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBounds(80, 40, 250, 30);
        add(titleLabel);

        // Username
        usernameLabel = new Label("Username:");
        usernameLabel.setBounds(50, 100, 100, 25);
        add(usernameLabel);

        usernameField = new TextField();
        usernameField.setBounds(160, 100, 180, 25);
        add(usernameField);

        // Password
        passwordLabel = new Label("Password:");
        passwordLabel.setBounds(50, 140, 100, 25);
        add(passwordLabel);

        passwordField = new TextField();
        passwordField.setEchoChar('*');
        passwordField.setBounds(160, 140, 180, 25);
        add(passwordField);

        // Login Button
        loginButton = new Button("Login");
        loginButton.setBounds(80, 200, 100, 35);
        loginButton.setBackground(new Color(46, 125, 50));
        loginButton.setForeground(Color.WHITE);
        loginButton.addActionListener(this);
        add(loginButton);

        // Clear Button
        clearButton = new Button("Clear");
        clearButton.setBounds(200, 200, 100, 35);
        clearButton.setBackground(new Color(211, 47, 47));
        clearButton.setForeground(Color.WHITE);
        clearButton.addActionListener(this);
        add(clearButton);

        // Don't have account? Sign Up
        signUpButton = new Button("Don't have an account? Sign Up");
        signUpButton.setBounds(70, 250, 240, 30);
        signUpButton.setBackground(new Color(25, 118, 210));
        signUpButton.setForeground(Color.WHITE);
        signUpButton.addActionListener(this);
        add(signUpButton);

        // Message Label
        messageLabel = new Label("");
        messageLabel.setBounds(50, 300, 300, 25);
        messageLabel.setAlignment(Label.CENTER);
        add(messageLabel);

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
        if (e.getSource() == loginButton) {
            handleLogin();
        } else if (e.getSource() == clearButton) {
            clearFields();
        } else if (e.getSource() == signUpButton) {
            openSignUpPage();
        }
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        // Validation
        if (username.isEmpty() || password.isEmpty()) {
            showMessage("All fields are required!", Color.RED);
            return;
        }

        // Authenticate user
        User user = userDAO.authenticateUser(username, password);

        if (user != null) {
            showMessage("Login successful! Welcome " + user.getUsername(), new Color(46, 125, 50));
            clearFields();

            // Open dashboard after 2 seconds
            new Thread(() -> {
                try {
                    Thread.sleep(2000);
                    openDashboard(user);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }).start();
        } else {
            showMessage("Invalid username or password!", Color.RED);
        }
    }

    private void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
        messageLabel.setText("");
    }

    private void showMessage(String message, Color color) {
        messageLabel.setText(message);
        messageLabel.setForeground(color);
    }

    private void openSignUpPage() {
        dispose(); // Close login page
        new SignUpPage(); // Open sign up page
    }

    private void openDashboard(User user) {
        dispose(); // Close login page
        new DashboardPage(user); // Open dashboard
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}
