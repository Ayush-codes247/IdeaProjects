import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class AWTCalc extends Frame implements ActionListener {
    //Components
    private TextField num1, num2, operation, res;
    private Button clrBtn, calcBtn;

    public AWTCalc() {
        setTitle("Calculator");
        setLayout(new GridLayout(5, 2, 10, 10));
        setSize(500, 500);

        //Fields
        add(new Label("Number 1: "));
        num1 = new TextField();
        num1.setBounds(10, 10, 20, 10);
        add(num1);

        add(new Label("Number 2: "));
        num2 = new TextField();
        num2.setBounds(10, 10, 20, 10);
        add(num2);

        add(new Label("Operation: "));
        operation = new TextField();
        operation.setBounds(5, 5, 10, 10);
        add(operation);

        add(new Label("Result: "));
        res = new TextField();
        res.setBounds(10, 10, 20, 10);
        res.setEditable(false);
        add(res);

        //Buttons
        calcBtn = new Button("calc");
        calcBtn.addActionListener(this);
        add(calcBtn);

        clrBtn = new Button("Clear");
        clrBtn.addActionListener(this);
        add(clrBtn);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == calcBtn) {
            double op1 = Double.parseDouble(num1.getText());
            double op2 = Double.parseDouble(num2.getText());
            String operand = operation.getText();
            switch(operand) {
                case "+":
                    res.setText(String.valueOf(op1 + op2));
                    break;

                case "-":
                    res.setText(String.valueOf(op1 - op2));
                    break;

                case "*":
                    res.setText(String.valueOf(op1 * op2));
                    break;

                case "/":
                    if (op2 != 0) {
                        res.setText(String.valueOf(op1 / op2));
                    } else {
                        res.setText("Cannot divide by zero");
                    }
                    break;
            }
        }
        if(e.getSource() == clrBtn) {
            res.setText("");
            num1.setText("");
            num2.setText("");
            operation.setText("");
            num1.requestFocus();
        }
    }

    public static void main(String[] args) {
        new AWTCalc();
    }
}
