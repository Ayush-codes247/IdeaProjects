package Class.AWT;

import java.awt.*;

public class Basic extends Frame {
    Basic(){
        Button button = new Button("Click Here!");
        button.setBounds(10, 10, 100, 100);
        add(button);
        setSize(300, 300);
        setVisible(true);
    }
}
