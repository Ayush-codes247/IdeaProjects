import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwingCalc extends JFrame implements ActionListener {
    //Components
    private JTextField display;

    //Buttons
    private JButton addBtn, subBtn, mulBtn, divBtn, equBtn, clrBtn, decBtn, delBtn;

    //Number Buttons
    private JButton[] numBtns = new JButton[10];

    private JPanel panel;
    private Font font =  new Font("Times New Roman", Font.PLAIN, 12);

    private double num1 = 0, num2 = 0, res = 0;
    private char operator;

    public SwingCalc() {
        setLayout(null);
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);

        //Create Display
        display = new JTextField();
        display.setBounds(50, 25, 300, 50);
        display.setFont(font);
        display.setEditable(false);
        add(display);

        //Create num buttons
        for(int i = 0; i < 10; i++) {
            numBtns[i] = new JButton(String.valueOf(i));
            numBtns[i].setFont(font);
            numBtns[i].addActionListener(this);
            numBtns[i].setFocusable(false);
        }

        //Create other buttons
        addBtn = new JButton("+");
        subBtn = new JButton("-");
        mulBtn = new JButton("*");
        divBtn = new JButton("/");
        equBtn = new JButton("=");
        clrBtn = new JButton("clr");
        decBtn = new JButton(".");
        delBtn = new JButton("Delete");

        JButton[] funcBtns = {addBtn, subBtn, mulBtn, equBtn, divBtn, decBtn, clrBtn, delBtn};
        for(JButton btn : funcBtns) {
            btn.setFont(font);
            btn.addActionListener(this);
            btn.setFocusable(false);
        }

        panel = new JPanel();
        panel.setBounds(50, 100, 300, 300);
        panel.setLayout(new GridLayout(4, 4, 10, 10));

        //Add buttons to panel
        panel.add(numBtns[1]);
        panel.add(numBtns[2]);
        panel.add(numBtns[3]);
        panel.add(addBtn);
        panel.add(numBtns[4]);
        panel.add(numBtns[5]);
        panel.add(numBtns[6]);
        panel.add(subBtn);
        panel.add(numBtns[7]);
        panel.add(numBtns[8]);
        panel.add(numBtns[9]);
        panel.add(mulBtn);
        panel.add(decBtn);
        panel.add(numBtns[0]);
        panel.add(equBtn);
        panel.add(divBtn);

        add(panel);

        delBtn.setBounds(50, 420, 145, 40);
        clrBtn.setBounds(150, 420, 145, 40);
        add(delBtn);
        add(clrBtn);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        for(int i = 0; i < 10; i++) {
            if (e.getSource() == numBtns[i]) {
                display.setText(display.getText().concat(String.valueOf(i)));
            }
        }

        if (e.getSource() == decBtn) {
            display.setText(display.getText().concat("."));
        }

        if(e.getSource() == addBtn) {
            num1 = Double.parseDouble(display.getText());
            display.setText("");
            operator = '+';
        }
        if(e.getSource() == subBtn) {
            num1 = Double.parseDouble(display.getText());
            display.setText("");
            operator = '-';
        }
        if(e.getSource() == mulBtn) {
            num1 = Double.parseDouble(display.getText());
            display.setText("");
            operator = '*';
        }
        if(e.getSource() == divBtn) {
            num1 = Double.parseDouble(display.getText());
            display.setText("");
            operator = '/';
        }
        if(e.getSource() == equBtn) {
            num2 = Double.parseDouble(display.getText());
            switch(operator) {
                case '+' -> display.setText(String.valueOf(num1 + num2));
                case '-' -> display.setText(String.valueOf(num1 - num2));
                case '*' -> display.setText(String.valueOf(num1 * num2));
                case '/' -> display.setText(String.valueOf(num1 / num2));
            }
        }

        if(e.getSource() == clrBtn) {
            display.setText("");
        }

        if(e.getSource() == delBtn) {
            String d = display.getText();
            if(!d.isEmpty()) {
                display.setText(d.substring(0, d.length() - 1));
            }
        }

    }

    public static void main(String[] args) {
        SwingCalc swingCalc = new SwingCalc();
        swingCalc.setVisible(true);
    }
}
