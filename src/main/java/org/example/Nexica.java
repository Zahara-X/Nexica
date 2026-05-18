package org.example;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Nexica extends JPanel implements ActionListener {
    private static final Logger logger = LoggerFactory.getLogger(Nexica.class);
    private final boolean[] keys = new boolean[256];
    private int ballX = 350, width = 100;
    private int ballY = 350, height = 100;
    private int wallX = 450,  wallY = 250;
    private int widthWX = 100, heightWY = 100;
    private int speed = 10;
    private boolean isRectangle = true;
    private double speedW = .0;
    public Nexica() {

        new Timer(16, this).start();
        this.setFocusable(true);
        this.requestFocusInWindow();

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                keys[e.getKeyCode()] = true;
            }

            @Override
            public void keyReleased(KeyEvent e) {
                keys[e.getKeyCode()] = false;
            }
        });
    }
    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int oldX = this.ballX;
        int oldY = this.ballY;
        if(keys[KeyEvent.VK_A] && ballX > 0) ballX -= speed;
        if(keys[KeyEvent.VK_D] && ballX < this.getWidth() - width) ballX += speed;
        if(keys[KeyEvent.VK_W] && ballY > 0) ballY -= speed;
        if(keys[KeyEvent.VK_S] && ballY < this.getHeight() - height) ballY += speed;
        wallX = Math.max(0, Math.min(wallX, this.getWidth() - width));
        wallY = Math.max(0, Math.min(wallY, this.getHeight() - height));
        speedW += .01;
        int nextWallX = (int)(0 + Math.sin(speedW) * this.getWidth() - width);
        int oldXW = this.wallX;
        wallX = nextWallX;
        if(wallX < 0 || wallX > this.getWidth() - width) wallX = oldXW;
        // Код принудительно, под тестовую архитектуру.
        // Не подлежит для работы, для практики самое то!
        if(collision(ballX, ballY)) {
            oldX += speed;
            oldX = Math.max(0, Math.min(oldX, this.getWidth() - width));
            ballX = oldX;
        }
        if(collision(ballX, ballY)) {
            oldY = Math.max(0, Math.min(oldY, this.getHeight() - height));
            ballY = oldY;
        }
        if(collision(ballX, ballY)) wallX = oldXW;
        this.repaint();
    }
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 =  (Graphics2D) g;
        g2.setColor(Color.RED);
        g2.fillRect(ballX, ballY, width, height);
        g2.setColor(Color.GREEN);
        g2.fillRect(wallX, wallY, widthWX, heightWY);
        Toolkit.getDefaultToolkit().sync(); // Vertical synchronization
    }
    public boolean collision(int a1, int a2) {
        boolean collisionX = a1 < wallX + widthWX && a1 + width > wallX;
        boolean collisionY = a2 < wallY + heightWY && a2 + height > wallY;
        return collisionX && collisionY;
    }
    public static void main(String[] args) {
        Nexica nexica = new Nexica();
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(1000, 650);
        window.setLocationRelativeTo(null); // center window
        window.setFocusable(true);
        window.getWindowFocusListeners();
        window.add(nexica);
        window.setVisible(true);
        nexica.requestFocusInWindow();
    }

}
