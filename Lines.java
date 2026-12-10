import javax.swing.*;
import java.awt.*;

public class Lines extends JFrame {
    public void paint(Graphics g) {
        g.drawLine(50, 50, 350, 350);
        g.drawLine(350, 50, 50, 350);
    }

    public static void main(String[] args) {
        Lines f = new Lines();
        f.setSize(400, 400);
        f.setDefaultCloseOperation(EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}