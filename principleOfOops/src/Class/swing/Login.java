package Class.swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame implements ActionListener {
    //Components
    JTextField username;
    JPasswordField password;
    Button submit;
    public Font font = new Font("Arial", Font.BOLD, 20);
    public Login() {
        setTitle("Login");
        setSize(400, 250);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // Important!
        setLocationRelativeTo(null);  // Center on screen
        setVisible(true);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(10, 10, 100, 20);
        add(userLabel);

        username = new JTextField();
        username.setBounds(120, 10, 200, 30);
        add(username);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(10, 50, 100, 20);
        add(passLabel);

        password = new JPasswordField();  // Use JPasswordField instead!
        password.setBounds(120, 50, 200, 30);
        add(password);

        submit = new Button("Submit");
        submit.addActionListener(this);
        submit.setBounds(10, 90, 100, 30);
        add(submit);
    }
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit) {
            String pass = new String(password.getPassword());
            if (username.getText().equals("Ayush") && pass.equals("1234")) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                dispose();
            }else{
                JOptionPane.showMessageDialog(this, "Login Failed!");
            }
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
