package org.example;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Set;

public class Nexica extends JPanel {
    private Set<Integer> keys = new HashSet<>();
    private static final int WIDTH = 1000;
    private static final int HEIGHT = 650;
    private float x = 350.f, width = 100.f;
    private float y = 350.f, heght = 100.f;
    private float x2 = 500.f, width2 = 100.f;
    private float y2 = 250.f, heght2 = 100.f;
    private float speed = 8.f, speedX = 8.f, speedY = 8.f;
    private short PACK;
    public Nexica() {
        this.setFocusable(true);
        this.requestFocus();
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
               keys.add(e.getKeyCode());
            }
            @Override
            public void keyReleased(KeyEvent e) {
              keys.remove(e.getKeyCode());
            }
        });
        new Timer(16, e -> {
            PACK = 0x0;
            float oldY = y;
            if(keys.contains(KeyEvent.VK_W) && y > 0) {
                PACK = 0x1;
                y -= speed;
            }
            if(keys.contains(KeyEvent.VK_S) && y < this.getHeight() - heght) {
                PACK = 0x2;
                y += speed;
            }
            float oldX = x;
            if(keys.contains(KeyEvent.VK_A) &&  x > 0) {
                PACK = 0x3;
                x -= speed;
            }
            if(keys.contains(KeyEvent.VK_D) &&  x < this.getWidth() - width) {
                PACK = 0x4;
                x += speed;
            }
            if(rectangle()) {
                if(PACK == 0x1) y2 -= speedY;
                if(PACK == 0x2) y2 += speedY;
                if(PACK == 0x3) x2 -= speedX;
                if(PACK == 0x4) x2 += speedX;
                x2 = Math.max(0, Math.min(x2, this.getWidth() - width2));
                y2 = Math.max(0, Math.min(y2, this.getHeight() - heght2));
            }
            float oldEAX = x2;
            float oldEAY = y2;
            if(rectangle()) {
                x2 = oldEAX;
                y2 = oldEAY;
                x = oldX;
                y = oldY;
            }
            this.repaint();
        }).start();
    }
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.RED);
        g2d.fillRect((int)x, (int)y, (int)width, (int) heght);

        g2d.setColor(Color.GREEN);
        g2d.fillRect((int)x2, (int)y2, (int)width, (int) heght);
        Toolkit.getDefaultToolkit().sync(); // Включаем вертикальную синхронизацию!
    }
    private boolean rectangle() {
        boolean collisionX = x < x2 + width2 && x + width > x2;
        boolean collisionY = y < y2 + heght2 && y + heght > y2;
        return collisionX && collisionY;
    }
    public static void main(String[] args) {
      JFrame window = new JFrame("Tagle");
      Nexica nexica = new Nexica();
      window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      window.setSize(new Dimension(WIDTH, HEIGHT));
      window.setLocationRelativeTo(null);
      window.setFocusable(true);
      window.getWindowFocusListeners();
      window.add(nexica);
      window.setVisible(true);
      nexica.requestFocusInWindow();
    }
}
