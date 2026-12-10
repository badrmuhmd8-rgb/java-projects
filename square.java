import javax.swing.*;
import java.awt.*;

public class square extends JFrame {
    public void paint(Graphics g) {
        g.drawLine(100, 100, 300, 100);
        g.drawLine(300, 100, 300, 300);
        g.drawLine(300, 300, 100, 300);
        g.drawLine(100, 300, 100, 100);
    }

    public static void main(String[] args) {
        square f = new square();
        f.setSize(400, 400);
        f.setDefaultCloseOperation(EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}