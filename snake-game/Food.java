import java.awt.*;
import java.util.Random;

public class Food {
    private Point position;
    private Color color;
    private Random random = new Random();

    public Food(Color color) {
        this.color = color;
        newFood();
    }

    public void newFood() {
        int x = random.nextInt(24) * 25;
        int y = random.nextInt(24) * 25;
        position = new Point(x, y);
    }

    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(position.x, position.y, 25, 25);
    }

    public Point getPosition() { return position; }
    public void setColor(Color c) { this.color = c; }
}
