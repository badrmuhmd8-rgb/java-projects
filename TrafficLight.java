import javax.swing.*;      // JFrame, JPanel, Timer
import java.awt.*;         // Graphics, Color, Font
import java.awt.event.*;   // MouseAdapter, MouseEvent

public class TrafficLight extends JPanel {

    int light = 0;           // 0 = red, 1 = yellow, 2 = green
    int seconds = 0;         // how long the current light has been on
    boolean paused = false;  // click the mouse to pause / resume

    public TrafficLight() {
        setPreferredSize(new Dimension(400, 500));

        // Timer: runs every 1000 ms (1 second)
        Timer t = new Timer(1000, e -> {
            if (!paused) {
                seconds++;
                int limit = (light == 1) ? 2 : 4;   // yellow lasts 2 s, red and green last 4 s
                if (seconds >= limit) {
                    seconds = 0;
                    // order: red -> green -> yellow -> red
                    if (light == 0) light = 2;
                    else if (light == 2) light = 1;
                    else light = 0;
                }
                repaint();  // redraw the window
            }
        });
        t.start();

        // Mouse click pauses or resumes the light
        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                paused = !paused;
                repaint();
            }
        });
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // ----- Sky and road -----
        g.setColor(new Color(200, 230, 255));
        g.fillRect(0, 0, 400, 500);
        g.setColor(Color.DARK_GRAY);
        g.fillRect(0, 430, 400, 70);

        // ----- Pole and light box -----
        g.fillRect(185, 340, 30, 90);
        g.setColor(Color.BLACK);
        g.fillRect(140, 40, 120, 300);

        // ----- 3 lamps drawn with a for loop -----
        Color[] colors = {Color.RED, Color.YELLOW, Color.GREEN};
        for (int i = 0; i < 3; i++) {
            if (i == light) g.setColor(colors[i]);  // the active lamp is lit
            else g.setColor(Color.GRAY);            // the others are off
            g.fillOval(165, 55 + i * 95, 70, 70);
        }

        // ----- Message on the road -----
        String msg;
        if (paused) msg = "PAUSED";
        else if (light == 0) msg = "STOP";
        else if (light == 1) msg = "SLOW DOWN";
        else msg = "GO";

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 28));
        int w = g.getFontMetrics().stringWidth(msg);
        g.drawString(msg, (400 - w) / 2, 475);  // centered text
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Traffic Light");
        f.add(new TrafficLight());
        f.pack();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
