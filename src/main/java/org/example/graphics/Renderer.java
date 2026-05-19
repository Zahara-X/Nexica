package org.example.graphics;
// Родительский класс, использует дочерние классы.
public abstract class Renderer {
      private int x, width;
      private int y, height;
      public Renderer(int x, int y, int width, int height) {
          this.x = x;
          this.y = y;
          this.x = (int)(1 + Math.random() * 500); // Диапазон от 1 до 500
          this.y = (int)(1 + Math.random() * 500); // Диапазон от 1 до 500
          this.width = width;
          this.height = height;
      }

      public void render(int x, int y) {
          this.x = x;
          this.y = y;
      }

    public void setX(int x) {
        this.x = x;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}