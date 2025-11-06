import java.awt.*;
import java.util.LinkedList;

public class Snake {
    private LinkedList<Point> body;
    private char direction = 'R';
    private Color color;
    
    public Snake(Color color) {
        this.color = color;
        body = new LinkedList<>();
        body.add(new Point(100, 100));
        body.add(new Point(75, 100));
        body.add(new Point(50, 100));
    }

     public void move(int unitSize) {
        Point head = new Point(body.getFirst());
        switch (direction) {
            case 'U' -> head.y -= unitSize;
            case 'D' -> head.y += unitSize;
            case 'L' -> head.x -= unitSize;
            case 'R' -> head.x += unitSize;
        }
        body.addFirst(head);
        body.removeLast();
    }

     public void grow() {
        body.addLast(new Point(body.getLast()));
    }

    public void draw(Graphics g) {
        for (int i = 0; i < body.size(); i++) {
            if (i == 0) g.setColor(color);
            else g.setColor(color.darker());
            g.fillRect(body.get(i).x, body.get(i).y, 25, 25);
        }
    }

    public void setDirection(char d) {
        if ((d == 'L' && direction != 'R') ||
            (d == 'R' && direction != 'L') ||
            (d == 'U' && direction != 'D') ||
            (d == 'D' && direction != 'U')) {
            direction = d;
        }
    }

    public char getDirection() { 
        return direction; 
    
    }

    public Point getHead() { 
        return body.getFirst(); 
    }

    public LinkedList<Point> getBody() { 
        return body; 
    }
    
}
