import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedList;

public class GamePanel extends JPanel implements ActionListener {
    static final int SCREEN_WIDTH = 600;
    static final int SCREEN_HEIGHT = 600;
    static final int UNIT_SIZE = 25;

    private Timer timer;
    private boolean running = false;
    private boolean paused = false;
    private int applesEaten = 0;

    private Snake snake;
    private Food food;
    private Level level;

    public GamePanel() {
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setFocusable(true);
        this.addKeyListener(new MyKeyAdapter());
        startGame();
    }

    public void startGame() {
        level = new Level();
        snake = new Snake(level.getSnakeColor());
        food = new Food(level.getFoodColor());
        this.setBackground(level.getBgColor());
        running = true;
        timer = new Timer(level.getDelay(), this);
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        if (running) {
            setBackground(level.getBgColor());
            food.draw(g);
            snake.draw(g);
            g.setColor(Color.white);
            g.setFont(new Font("Ink Free", Font.BOLD, 25));
            g.drawString("Score: " + applesEaten + "  Level: " + level.getLevelNum(), 10, 30);
            if (paused) {
                g.setColor(Color.yellow);
                g.setFont(new Font("Ink Free", Font.BOLD, 40));
                g.drawString("Paused", 240, 300);
            }
        } else gameOver(g);
    }

    public void move() {
        snake.move(UNIT_SIZE);
    }

    public void checkApple() {
        if (snake.getHead().equals(food.getPosition())) {
            snake.grow();
            applesEaten++;
            food.newFood();
            if (applesEaten % 5 == 0) nextLevel();
        }
    }

    public void checkCollisions() {
        LinkedList<Point> body = snake.getBody();
        Point head = snake.getHead();

        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) running = false;
        }
        if (head.x < 0 || head.x >= SCREEN_WIDTH || head.y < 0 || head.y >= SCREEN_HEIGHT)
            running = false;

        if (!running) timer.stop();
    }

    public void nextLevel() {
        level.nextLevel();
        timer.setDelay(level.getDelay());
        snake = new Snake(level.getSnakeColor());
        food.setColor(level.getFoodColor());
        setBackground(level.getBgColor());
    }

    public void togglePause() {
        if (!running) return;
        paused = !paused;
        if (paused) timer.stop();
        else timer.start();
    }

    public void gameOver(Graphics g) {
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 50));
        g.drawString("Game Over", 180, 300);
        g.setFont(new Font("Ink Free", Font.BOLD, 25));
        g.drawString("Score: " + applesEaten, 240, 350);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running && !paused) {
            move();
            checkApple();
            checkCollisions();
        }
        repaint();
    }

    public class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT -> snake.setDirection('L');
                case KeyEvent.VK_RIGHT -> snake.setDirection('R');
                case KeyEvent.VK_UP -> snake.setDirection('U');
                case KeyEvent.VK_DOWN -> snake.setDirection('D');
                case KeyEvent.VK_SPACE -> togglePause(); // pause/resume
            }
        }
    }
}
