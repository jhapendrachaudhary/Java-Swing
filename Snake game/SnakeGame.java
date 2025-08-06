import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.*;

public class SnakeGame extends JPanel implements ActionListener, KeyListener {

    private class Tile {
        int x, y;
        Tile(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (o instanceof Tile) {
                Tile other = (Tile) o;
                return this.x == other.x && this.y == other.y;
            }
            return false;
        }
    }

    int boardHeight;
    int boardWidth;
    BufferedImage foodImage;
    int tileSize = 25;
    Tile snakeHead;
    Tile snakeFood;
    ArrayList<Tile> snakeBody;
    Random random;
    Timer gameLoop;
    int velocityx;
    int velocityy;
    boolean gameOver = false;

    SnakeGame(int boardHeight, int boardWidth) {
        this.boardHeight = boardHeight;
        this.boardWidth = boardWidth;
        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        setBackground(Color.BLACK);

        initializeGame();

        setFocusable(true);
        addKeyListener(this);
        gameLoop = new Timer(150, this);
        gameLoop.start();
    }

    public void initializeGame() {
        snakeHead = new Tile(5, 5);
        snakeBody = new ArrayList<>();
        snakeFood = new Tile(0, 0);
        velocityx = 0;
        velocityy = 1;
        gameOver = false;

        if (random == null) random = new Random();
        loadFoodImage();
        placeFood();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        // Draw grid
        g.setColor(Color.DARK_GRAY);
        for (int x = 0; x < boardWidth; x += tileSize) {
            g.drawLine(x, 0, x, boardHeight);
        }
        for (int y = 0; y < boardHeight; y += tileSize) {
            g.drawLine(0, y, boardWidth, y);
        }

        // Draw food
        if (foodImage != null) {
            g.drawImage(foodImage, snakeFood.x * tileSize, snakeFood.y * tileSize, tileSize, tileSize, null);
        } else {
            g.setColor(Color.RED);
            g.fillOval(snakeFood.x * tileSize, snakeFood.y * tileSize, tileSize, tileSize);
        }

        // Draw snake head
        g.setColor(Color.GREEN);
        g.fillRect(snakeHead.x * tileSize, snakeHead.y * tileSize, tileSize, tileSize);

        // Draw snake body
        g.setColor(new Color(34, 139, 34));
        for (Tile bodyPart : snakeBody) {
            g.fillRect(bodyPart.x * tileSize, bodyPart.y * tileSize, tileSize, tileSize);
        }

        // Game over text
        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over!", boardWidth / 3, boardHeight / 2);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Press R to Restart", boardWidth / 3 + 10, boardHeight / 2 + 40);
        }
    }

    public void loadFoodImage() {
        try {
            URL imageURL = getClass().getResource("/apple.png");
            foodImage = ImageIO.read(imageURL);
        } catch (IOException | IllegalArgumentException e) {
            foodImage = null;
        }
    }

    public void placeFood() {
        while (true) {
            int x = random.nextInt(boardWidth / tileSize);
            int y = random.nextInt(boardHeight / tileSize);
            Tile newFood = new Tile(x, y);
            if (!newFood.equals(snakeHead) && !snakeBody.contains(newFood)) {
                snakeFood = newFood;
                return;
            }
        }
    }

    public void move() {
        snakeBody.add(0, new Tile(snakeHead.x, snakeHead.y));

        snakeHead.x += velocityx;
        snakeHead.y += velocityy;

        if (collision(snakeHead, snakeFood)) {
            placeFood();
        } else {
            snakeBody.remove(snakeBody.size() - 1);
        }
    }

    public boolean collision(Tile t1, Tile t2) {
        return t1.x == t2.x && t1.y == t2.y;
    }

    public void checkGameOver() {
        if (snakeHead.x < 0 || snakeHead.x >= boardWidth / tileSize ||
            snakeHead.y < 0 || snakeHead.y >= boardHeight / tileSize) {
            gameOver = true;
        }

        for (Tile bodyPart : snakeBody) {
            if (collision(snakeHead, bodyPart)) {
                gameOver = true;
                break;
            }
        }

        if (gameOver) {
            gameLoop.stop();
            repaint();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            move();
            checkGameOver();
            repaint();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (!gameOver) {
            if (key == KeyEvent.VK_UP && velocityy != 1) {
                velocityx = 0;
                velocityy = -1;
            } else if (key == KeyEvent.VK_DOWN && velocityy != -1) {
                velocityx = 0;
                velocityy = 1;
            } else if (key == KeyEvent.VK_LEFT && velocityx != 1) {
                velocityx = -1;
                velocityy = 0;
            } else if (key == KeyEvent.VK_RIGHT && velocityx != -1) {
                velocityx = 1;
                velocityy = 0;
            }
        }

        if (gameOver && key == KeyEvent.VK_R) {
            initializeGame();
            gameLoop.start();
            repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
    @Override
    public void keyTyped(KeyEvent e) {}
}
