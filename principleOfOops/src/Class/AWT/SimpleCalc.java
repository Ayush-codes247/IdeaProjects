package Class.AWT;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class SimpleCalc extends Frame implements ActionListener{
//    Components:
    private TextField number1, number2, result;
    private Button addButton, clearButton;
    private Label label1, label2, label3;

    public SimpleCalc() {
        setTitle("Simple Calculator");
        setLayout(new GridLayout(4, 2, 10, 10));
        setSize(500, 500);

        //Fields
        add(new Label("Number 1: "));
        number1 = new TextField();
        add(number1);
        add(new Label("Number 2: "));
        number2 = new TextField();
        add(number2);
        add(new Label("Result: "));
        result = new TextField();
        result.setEditable(false);
        result.setBackground(Color.gray);
        add(result);

        //Buttons
        addButton = new Button("Add Numbers");
        addButton.addActionListener(this);
        add(addButton);
        clearButton = new Button("Clear");
        clearButton.addActionListener(this);
        add(clearButton);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        // Center the window on screen
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == addButton){
            double num1 = Double.parseDouble(number1.getText());
            double num2 = Double.parseDouble(number2.getText());
            double res = num1 + num2;
            result.setText(String.valueOf(res));
        }else if(e.getSource() == clearButton){
            result.setText("");
            number1.setText("");
            number2.setText("");
            number1.requestFocus();
        }
    }
}
