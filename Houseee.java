import java.awt.*;
import javax.swing.*;

public class Houseee extends JFrame {

    public Houseee() {
        setTitle("My House");
        setSize(900, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void paint(Graphics g) {
        super.paint(g);

        // Sky
        g.setColor(new Color(130, 200, 250));
        g.fillRect(0, 0, 900, 650);

        // Sun
        g.setColor(Color.YELLOW);
        g.fillOval(730, 50, 90, 90);

        // Clouds
        g.setColor(Color.WHITE);
        g.fillOval(80, 100, 80, 70);
        g.fillOval(120, 70, 90, 90);
        g.fillOval(180, 100, 80, 70);

        g.fillOval(550, 90, 70, 60);
        g.fillOval(590, 60, 80, 80);
        g.fillOval(640, 90, 70, 60);

        // Ground
        g.setColor(Color.GREEN);
        g.fillRect(0, 490, 900, 160);

        // Tree
        g.setColor(new Color(140, 80, 40));
        g.fillRect(100, 340, 45, 150);

        g.setColor(Color.GREEN);
        g.fillOval(40, 230, 170, 170);

        // Fence
        g.setColor(new Color(150, 80, 30));
        g.fillRect(0, 420, 900, 15);

        for (int i = 0; i < 900; i += 45) {
            g.fillRect(i, 390, 18, 100);
        }

        // Chimney
        g.setColor(Color.BLACK);
        g.fillRect(520, 180, 40, 100);

        // Houseee
        g.setColor(Color.BLUE);
        g.fillRect(280, 300, 370, 190);

        // Roof
        g.setColor(Color.MAGENTA);
        int[] x = {260, 465, 670};
        int[] y = {300, 160, 300};
        g.fillPolygon(x, y, 3);

        // Windows
        g.setColor(Color.WHITE);
        g.fillRect(310, 340, 55, 65);
        g.fillRect(375, 340, 55, 65);
        g.fillRect(500, 340, 55, 65);
        g.fillRect(565, 340, 55, 65);

        // Door
        g.setColor(Color.BLACK);
        g.fillRect(420, 400, 90, 90);

        // Door handle
        g.setColor(Color.YELLOW);
        g.fillOval(490, 445, 10, 10);

        // Road
        g.setColor(Color.LIGHT_GRAY);
        int[] a = {420, 510, 540, 390};
        int[] b = {490, 490, 650, 650};
        g.fillPolygon(a, b, 4);

        // Flowers
        flower(g, 100, 550, Color.RED);
        flower(g, 280, 570, Color.MAGENTA);
        flower(g, 600, 550, Color.PINK);
        flower(g, 750, 570, Color.WHITE);
    }

    static void flower(Graphics g, int x, int y, Color c) {

        g.setColor(c);
        g.fillOval(x, y-20, 20, 20);
        g.fillOval(x-20, y, 20, 20);
        g.fillOval(x+20, y, 20, 20);
        g.fillOval(x, y+15, 20, 20);

        g.setColor(Color.YELLOW);
        g.fillOval(x, y, 20, 20);

        g.setColor(Color.GREEN);
        g.fillRect(x+8, y+35, 5, 35);
    }

    public static void main(String[] args) {
        new Houseee();
    }
}
