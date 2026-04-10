package Class.AWT;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class SmileyAWT extends Frame {

    public SmileyAWT() {
        super("Smiley Face using AWT");
        setSize(400, 400);
        setVisible(true);

        // Close window on close button click
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });
    }

    public void paint(Graphics g) {
        // Face outline
        g.setColor(Color.YELLOW);
        g.fillOval(50, 50, 300, 300);

        // Face border
        g.setColor(Color.BLACK);
        g.drawOval(50, 50, 300, 300);

        // Eyes
        g.setColor(Color.BLACK);
        g.fillOval(120, 130, 40, 40);
        g.fillOval(240, 130, 40, 40);

        // Smile
        g.drawArc(120, 200, 160, 100, 0, -180);
    }

    public static void main(String[] args) {
        new SmileyAWT();
    }
}

