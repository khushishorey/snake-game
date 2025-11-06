import java.awt.*;

public class Level {
    private int levelNum = 1;
    private int delay = 150;
    private Color snakeColor = Color.green;
    private Color bgColor = Color.black;
    private Color foodColor = Color.red;

    public void nextLevel() {
        levelNum++;
        delay = Math.max(60, delay - 15);
        switch (levelNum % 5) {
            case 1 -> { snakeColor = Color.green; bgColor = Color.black; foodColor = Color.red; }
            case 2 -> { snakeColor = new Color(0,150,255); bgColor = new Color(10,10,30); foodColor = new Color(255,80,80); }
            case 3 -> { snakeColor = new Color(255,200,0); bgColor = new Color(30,10,0); foodColor = Color.orange; }
            case 4 -> { snakeColor = new Color(255,105,180); bgColor = new Color(20,0,20); foodColor = new Color(0,255,150); }
            case 0 -> { snakeColor = new Color(180,0,255); bgColor = new Color(0,0,30); foodColor = new Color(255,255,0); }
        }
    }

    public int getLevelNum() { return levelNum; }
    public int getDelay() { return delay; }
    public Color getSnakeColor() { return snakeColor; }
    public Color getBgColor() { return bgColor; }
    public Color getFoodColor() { return foodColor; }
}
