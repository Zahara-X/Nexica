package org.example;

import org.example.cubes.Cube;
import org.example.graphics.Renderer;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Nexica extends JPanel {
    private final List<Renderer> renderers = new ArrayList<>(); // Используем список сущностей.
    private static double radiansE = 0.;
    private static int SET_KEY = 40;
    private static Number elements = 40;
    private static Color[] colors = new Color[elements.intValue()];
    private static final double[] speedsX = new double[elements.intValue()];
    private static final double[] speedsY = new double[elements.intValue()];
    private static final double[] animalsX = new double[elements.intValue()];
    private static final double[] animalsY = new double[elements.intValue()];
    private static final byte[][] matrix = new byte[32][32];
    private static Random rand = new Random();
    static {
        for(int i = 0; i < SET_KEY; i++) {
            speedsY[i] = (rand.nextBoolean() ? 1 : -1) * (1 + rand.nextInt(16));
            speedsX[i] = (rand.nextBoolean() ?  1 : -1) * (1 + rand.nextInt(16));
        }
        // Создаем клетку, квадратов!
        for (byte[] bytes : matrix) {
            Arrays.fill(bytes, (byte) 1);
        }
    }
    public Nexica() {
        for(int i = 0; i < SET_KEY; i++) {
            animalsX[i] = 300 + (i * 110);
            animalsY[i] = 300;
            renderers.add(new Cube((int)animalsX[i], (int)animalsY[i], 100, 100));
        }
        new Timer(16, e -> {
            radiansE += 1.;
            for(int i = 0; i < SET_KEY; i++) {
                animalsX[i] += (int) speedsX[i];
                animalsY[i] += (int) speedsY[i];

                if (animalsX[i] < 0 || animalsX[i] > this.getWidth() - 100) {
                    animalsX[i] = Math.max(0, Math.min(animalsX[i], this.getWidth() - 100));
                    speedsX[i] = -speedsX[i];
                    colors[i] = randomColor();
                }
                if(animalsY[i] < 0 || animalsY[i] > this.getHeight() - 100) {
                    animalsY[i] = Math.max(0, Math.min(animalsY[i], this.getHeight() - 100));
                    speedsY[i] = -speedsY[i];
                    colors[i] = randomColor();
                }
                if(!renderers.isEmpty() && i < renderers.size()) {
                    renderers.get(i).render((int) animalsX[i], (int) animalsY[i]);
                }
            }
            repaint();
        }).start();
    }
    public Color randomColor() {
        return new Color((int) (Math.random() * 0xFF), (int)(Math.random() * 0xFF), (int) (Math.random() * 0xFF));
    }
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        for (int i = 0; i < renderers.size(); i++) {
            int centerX = renderers.get(i).getX() + renderers.get(i).getWidth() / 2;
            int centerY = renderers.get(i).getY() + renderers.get(i).getHeight() / 2;
            int rendererWidth = renderers.get(i).getWidth();
            int rendererHeight = renderers.get(i).getHeight();
            int x = renderers.get(i).getX();
            int y = renderers.get(i).getY();
            double radians = Math.toRadians(radiansE);
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setColor(colors[i]);
            g2d.rotate(radians, centerX, centerY);
            g2d.fillRect(x, y, rendererWidth, rendererHeight);
            g2d.dispose();
        }
        int size = 100;
        int elementWidth = matrix.length * 100;
        int elementHeight = matrix[0].length * 100;
        int drawX = (this.getWidth() - elementWidth) / 2;
        int drawY = (this.getHeight() - elementHeight) / 2;
        g2.setColor(Color.BLACK);
        for(int i = 0; i < matrix.length; i++) {
            for(int  j = 0; j < matrix[i].length; j++) {
              int drawE = (i * size) + drawX;
              int drawL = (j * size) + drawY;
              g2.drawRect(drawE, drawL, size, size);
            }
        }
        Toolkit.getDefaultToolkit().sync(); // Включаем вертикальную синхронизацию.
    }
    public static void main(String[] args) {
        JFrame window = new JFrame("Toolkit");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(new Dimension(1000,650));
        window.setLocationRelativeTo(null);
        window.add(new Nexica());
        window.setVisible(true);
    }
}
