
import javax.swing.*;
import java.awt.*;

public class House extends JFrame {
    public void paint(Graphics g) {
       
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, 800, 600);

      
        g.setColor(Color.GREEN);
        g.fillRect(0, 500, 800, 100);

       
        g.setColor(Color.YELLOW);
        g.fillOval(540, 100, 70, 70);

     
        g.setColor(Color.WHITE);
        g.fillOval(340, 50, 50, 50);
        g.fillOval(375, 45, 55, 55);
        g.fillOval(410, 50, 60, 50);
        g.fillOval(570, 100, 50, 50);
        g.fillOval(610, 100, 50, 50);
        g.fillOval(650, 115, 50, 50);

      
        g.setColor(new Color(139, 90, 60));
        g.fillRect(62, 310, 30, 190);
        g.setColor(Color.GREEN);
        g.fillOval(3, 168, 150, 150);

        // المدخنة
        g.setColor(Color.BLACK);
        g.fillRect(272, 147, 20, 50);

       
        g.setColor(Color.BLUE);
        g.fillRect(192, 247, 300, 250);

       
        g.setColor(Color.MAGENTA);
        int[] x = {192, 342, 492};
        int[] y = {247, 147, 247};
        g.fillPolygon(x, y, 3);

       
        g.setColor(Color.WHITE);
        g.fillRect(212, 297, 52, 60);
        g.fillRect(412, 297, 52, 60);
        g.setColor(Color.BLUE);
        g.drawLine(238, 297, 238, 357);
        g.drawLine(438, 297, 438, 357);

        
        g.setColor(Color.BLACK);
        g.fillRect(302, 397, 70, 100);
    }

    public static void main(String[] args) {
        House f = new House();
        f.setTitle("Drawing House");
        f.setSize(780, 600);
        f.setDefaultCloseOperation(EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}