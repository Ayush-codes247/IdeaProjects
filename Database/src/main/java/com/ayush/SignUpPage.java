package com.ayush;

import java.awt.*;
import java.awt.event.*;

public class SignUpPage extends Frame implements ActionListener {

    // Components
    private Label titleLabel, usernameLabel, emailLabel, passwordLabel, confirmPassLabel;
    private TextField usernameField, emailField;
    private TextField passwordField, confirmPassField;
    private Button signUpButton, clearButton, loginButton;
    private Label messageLabel;

    private UserDAO userDAO;

    public SignUpPage() {
        userDAO = new UserDAO();

        // Frame settings
        setTitle("User Sign Up");
        setSize(400, 500);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);

        // Title
        titleLabel = new Label("Create New Account");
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

        // Email
        emailLabel = new Label("Email:");
        emailLabel.setBounds(50, 140, 100, 25);
        add(emailLabel);

        emailField = new TextField();
        emailField.setBounds(160, 140, 180, 25);
        add(emailField);

        // Password
        passwordLabel = new Label("Password:");
        passwordLabel.setBounds(50, 180, 100, 25);
        add(passwordLabel);

        passwordField = new TextField();
        passwordField.setEchoChar('*');
        passwordField.setBounds(160, 180, 180, 25);
        add(passwordField);

        // Confirm Password
        confirmPassLabel = new Label("Confirm Password:");
        confirmPassLabel.setBounds(50, 220, 100, 25);
        add(confirmPassLabel);

        confirmPassField = new TextField();
        confirmPassField.setEchoChar('*');
        confirmPassField.setBounds(160, 220, 180, 25);
        add(confirmPassField);

        // Sign Up Button
        signUpButton = new Button("Sign Up");
        signUpButton.setBounds(80, 280, 100, 35);
        signUpButton.setBackground(new Color(46, 125, 50));
        signUpButton.setForeground(Color.WHITE);
        signUpButton.addActionListener(this);
        add(signUpButton);

        // Clear Button
        clearButton = new Button("Clear");
        clearButton.setBounds(200, 280, 100, 35);
        clearButton.setBackground(new Color(211, 47, 47));
        clearButton.setForeground(Color.WHITE);
        clearButton.addActionListener(this);
        add(clearButton);

        // Already have account? Login
        loginButton = new Button("Already have an account? Login");
        loginButton.setBounds(80, 330, 220, 30);
        loginButton.setBackground(new Color(25, 118, 210));
        loginButton.setForeground(Color.WHITE);
        loginButton.addActionListener(this);
        add(loginButton);

        // Message Label
        messageLabel = new Label("");
        messageLabel.setBounds(50, 380, 300, 25);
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
        if (e.getSource() == signUpButton) {
            handleSignUp();
        } else if (e.getSource() == clearButton) {
            clearFields();
        } else if (e.getSource() == loginButton) {
            openLoginPage();
        }
    }

    private void handleSignUp() {
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        String confirmPassword = confirmPassField.getText();

        // Validation
        if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            showMessage("All fields are required!", Color.RED);
            return;
        }

        if (username.length() < 3) {
            showMessage("Username must be at least 3 characters!", Color.RED);
            return;
        }

        if (!isValidEmail(email)) {
            showMessage("Invalid email format!", Color.RED);
            return;
        }

        if (password.length() < 6) {
            showMessage("Password must be at least 6 characters!", Color.RED);
            return;
        }

        if (!password.equals(confirmPassword)) {
            showMessage("Passwords do not match!", Color.RED);
            return;
        }

        // Check if username exists
        if (userDAO.usernameExists(username)) {
            showMessage("Username already exists!", Color.RED);
            return;
        }

        // Check if email exists
        if (userDAO.emailExists(email)) {
            showMessage("Email already registered!", Color.RED);
            return;
        }

        // Register user
        User user = new User(username, email, password);
        if (userDAO.registerUser(user)) {
            showMessage("Registration successful! Please login.", new Color(46, 125, 50));
            clearFields();
            // Optionally, open login page after 2 seconds
            new Thread(() -> {
                try {
                    Thread.sleep(2000);
                    openLoginPage();
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }).start();
        } else {
            showMessage("Registration failed! Try again.", Color.RED);
        }
    }

    private void clearFields() {
        usernameField.setText("");
        emailField.setText("");
        passwordField.setText("");
        confirmPassField.setText("");
        messageLabel.setText("");
    }

    private void showMessage(String message, Color color) {
        messageLabel.setText(message);
        messageLabel.setForeground(color);
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    private void openLoginPage() {
        dispose(); // Close sign up page
        new LoginPage(); // Open login page
    }

    public static void main(String[] args) {
        new SignUpPage();
    }
}
