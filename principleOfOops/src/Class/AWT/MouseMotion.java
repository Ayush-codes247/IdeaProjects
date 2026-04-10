package Class.AWT;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

public class MouseMotion extends Frame implements MouseMotionListener {

    public MouseMotion() throws HeadlessException {
        addMouseMotionListener(this);
        setSize(500, 500);
        setVisible(true);
        setLayout(null);
    }

    public void mouseDragged(MouseEvent e) {
        Graphics g  = this.getGraphics();
        g.setColor(Color.green);
        g.fillRect(e.getX(), e.getY(), 10, 10);
    }

    public void mouseMoved(MouseEvent e) {

    }
}
