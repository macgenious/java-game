import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Main game class for Brick Breaker.
 * Implements the game loop, collision detection, and level management.
 * Demonstrates the Strategy Pattern through power-up handling.
 */
public class BrickBreakerGame extends JPanel implements ActionListener, KeyListener {
    // Screen dimensions
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    
    // Game state
    private Timer gameTimer;
    private Ball ball;
    private List<Ball> extraBalls;
    private Paddle paddle;
    private List<Brick> bricks;
    private int score;
    private int level;
    private int lives;
    private boolean gameRunning;
    private boolean gameOver;
    private boolean levelComplete;
    
    // Keyboard state
    private boolean leftPressed;
    private boolean rightPressed;
    
    // Random generator for procedural level generation
    private Random random;
    
    /**
     * Constructs a new Brick Breaker game instance
     */
    public BrickBreakerGame() {
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(new Color(20, 20, 40));
        this.setFocusable(true);
        this.addKeyListener(this);
        
        random = new Random();
        extraBalls = new ArrayList<>();
        
        initGame();
        
        // Game loop - 60 FPS
        gameTimer = new Timer(1000 / 60, this);
        gameTimer.start();
    }
    
    /**
     * Initializes the game state
     */
    private void initGame() {
        score = 0;
        level = 1;
        lives = 3;
        gameRunning = false;
        gameOver = false;
        levelComplete = false;
        
        paddle = new Paddle(WIDTH, HEIGHT);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        extraBalls.clear();
        
        generateLevel(level);
    }
    
    /**
     * Procedurally generates a level with increasing difficulty.
     * Uses algorithms to create interesting brick patterns.
     * 
     * @param levelNum The level number to generate
     */
    private void generateLevel(int levelNum) {
        bricks = new ArrayList<>();
        
        int brickWidth = 70;
        int brickHeight = 25;
        int padding = 5;
        int offsetX = 35;
        int offsetY = 60;
        
        // Calculate rows and columns based on level
        int rows = Math.min(5 + levelNum, 10);
        int cols = 10;
        
        // Different generation patterns based on level
        switch (levelNum % 4) {
            case 1: // Pyramid pattern
                generatePyramidPattern(brickWidth, brickHeight, padding, offsetX, offsetY, levelNum);
                break;
            case 2: // Checkerboard pattern
                generateCheckerboardPattern(brickWidth, brickHeight, padding, offsetX, offsetY, rows, cols, levelNum);
                break;
            case 3: // Diamond pattern
                generateDiamondPattern(brickWidth, brickHeight, padding, offsetX, offsetY, levelNum);
                break;
            default: // Standard grid with random holes
                generateGridPattern(brickWidth, brickHeight, padding, offsetX, offsetY, rows, cols, levelNum);
                break;
        }
    }
    
    /**
     * Generates a pyramid pattern of bricks
     */
    private void generatePyramidPattern(int brickWidth, int brickHeight, int padding, int offsetX, int offsetY, int level) {
        int rows = Math.min(8 + level / 2, 12);
        
        for (int row = 0; row < rows; row++) {
            int bricksInRow = rows - row;
            int rowOffset = offsetX + (row * (brickWidth + padding) / 2);
            
            for (int col = 0; col < bricksInRow; col++) {
                int x = rowOffset + col * (brickWidth + padding);
                int y = offsetY + row * (brickHeight + padding);
                int hitPoints = Math.min(1 + level / 3 + random.nextInt(2), 4);
                
                bricks.add(new Brick(x, y, brickWidth, brickHeight, hitPoints));
            }
        }
    }
    
    /**
     * Generates a checkerboard pattern of bricks
     */
    private void generateCheckerboardPattern(int brickWidth, int brickHeight, int padding, int offsetX, int offsetY, int rows, int cols, int level) {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                // Skip bricks in checkerboard pattern
                if ((row + col) % 2 == 0) continue;
                
                int x = offsetX + col * (brickWidth + padding);
                int y = offsetY + row * (brickHeight + padding);
                int hitPoints = Math.min(1 + level / 3 + random.nextInt(2), 4);
                
                bricks.add(new Brick(x, y, brickWidth, brickHeight, hitPoints));
            }
        }
    }
    
    /**
     * Generates a diamond pattern of bricks
     */
    private void generateDiamondPattern(int brickWidth, int brickHeight, int padding, int offsetX, int offsetY, int level) {
        int centerRow = 5;
        int maxWidth = 10;
        
        for (int row = 0; row < centerRow * 2; row++) {
            int width = (row < centerRow) ? row + 1 : (centerRow * 2 - row);
            int rowOffset = offsetX + (maxWidth - width) * (brickWidth + padding) / 2;
            
            for (int col = 0; col < width; col++) {
                int x = rowOffset + col * (brickWidth + padding);
                int y = offsetY + row * (brickHeight + padding);
                int hitPoints = Math.min(1 + level / 3 + random.nextInt(2), 4);
                
                bricks.add(new Brick(x, y, brickWidth, brickHeight, hitPoints));
            }
        }
    }
    
    /**
     * Generates a standard grid pattern with random holes
     */
    private void generateGridPattern(int brickWidth, int brickHeight, int padding, int offsetX, int offsetY, int rows, int cols, int level) {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                // Randomly skip some bricks (more holes at higher levels)
                if (random.nextInt(100) < level * 2) continue;
                
                int x = offsetX + col * (brickWidth + padding);
                int y = offsetY + row * (brickHeight + padding);
                int hitPoints = Math.min(1 + level / 3 + random.nextInt(2), 4);
                
                bricks.add(new Brick(x, y, brickWidth, brickHeight, hitPoints));
            }
        }
    }
    
    /**
     * Main game loop - called every frame
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning && !gameOver && !levelComplete) {
            update();
        }
        repaint();
    }
    
    /**
     * Updates game logic (separated from rendering)
     */
    private void update() {
        // Handle keyboard input
        if (leftPressed) {
            paddle.moveLeft();
        }
        if (rightPressed) {
            paddle.moveRight();
        }
        
        // Update ball
        ball.update();
        
        // Update extra balls
        for (int i = extraBalls.size() - 1; i >= 0; i--) {
            Ball extraBall = extraBalls.get(i);
            extraBall.update();
            
            // Remove extra balls that fall off screen
            if (extraBall.isOutOfBounds(HEIGHT)) {
                extraBalls.remove(i);
            }
        }
        
        // Check collision detection
        checkCollisions();
        
        // Check if ball fell off screen
        if (ball.isOutOfBounds(HEIGHT)) {
            lives--;
            if (lives <= 0) {
                gameOver = true;
                gameRunning = false;
            } else {
                resetBall();
            }
        }
        
        // Check if level is complete
        boolean allBricksDestroyed = true;
        for (Brick brick : bricks) {
            if (!brick.isDestroyed()) {
                allBricksDestroyed = false;
                break;
            }
        }
        
        if (allBricksDestroyed) {
            levelComplete = true;
            gameRunning = false;
        }
    }
    
    /**
     * Precise collision detection between game entities.
     * Demonstrates the Strategy Pattern when power-ups are collected.
     */
    private void checkCollisions() {
        // Check all balls (main + extra)
        List<Ball> allBalls = new ArrayList<>();
        allBalls.add(ball);
        allBalls.addAll(extraBalls);
        
        for (Ball currentBall : allBalls) {
            // Wall collisions
            if (currentBall.getX() - currentBall.getRadius() <= 0 || 
                currentBall.getX() + currentBall.getRadius() >= WIDTH) {
                currentBall.reverseX();
            }
            
            if (currentBall.getY() - currentBall.getRadius() <= 0) {
                currentBall.reverseY();
            }
            
            // Paddle collision
            Rectangle ballBounds = new Rectangle(
                (int)(currentBall.getX() - currentBall.getRadius()),
                (int)(currentBall.getY() - currentBall.getRadius()),
                currentBall.getRadius() * 2,
                currentBall.getRadius() * 2
            );
            
            if (ballBounds.intersects(paddle.getBounds())) {
                // Only bounce if ball is moving downward (prevent multiple bounces)
                if (currentBall.getVelocityY() > 0) {
                    // Calculate hit position for angle adjustment
                    double hitPos = (currentBall.getX() - paddle.getX()) / paddle.getWidth();
                    double angle = (hitPos - 0.5) * Math.PI * 0.6; // Max 54 degrees
                    
                    double speed = Math.sqrt(
                        currentBall.getVelocityX() * currentBall.getVelocityX() + 
                        currentBall.getVelocityY() * currentBall.getVelocityY()
                    );
                    
                    // Set new velocity components based on angle
                    double newVelX = speed * Math.sin(angle);
                    double newVelY = -Math.abs(speed * Math.cos(angle)); // Negative = upward
                    
                    currentBall.setVelocityY(newVelY);
                    // Update X velocity through Ball class
                    currentBall.setVelocityX(newVelX);
                    
                    // Ensure ball is above paddle to prevent getting stuck
                    currentBall.setY(paddle.getY() - currentBall.getRadius());
                }
            }
            
            // Brick collisions
            for (Brick brick : bricks) {
                if (brick.isDestroyed()) continue;
                
                if (ballBounds.intersects(brick.getBounds())) {
                    boolean destroyed = brick.hit();
                    
                    if (destroyed) {
                        score += 10 * level;
                        
                        // Check for power-up drop (Strategy Pattern integration)
                        PowerUpStrategy powerUp = brick.getPowerUpDrop();
                        if (powerUp != null) {
                            // Delegate power-up logic to strategy object
                            paddle.applyPowerUp(powerUp, this);
                        }
                    }
                    
                    // Determine collision side for accurate ball reflection
                    double ballCenterX = currentBall.getX();
                    double ballCenterY = currentBall.getY();
                    double brickCenterX = brick.getX() + brick.getWidth() / 2.0;
                    double brickCenterY = brick.getY() + brick.getHeight() / 2.0;
                    
                    double dx = ballCenterX - brickCenterX;
                    double dy = ballCenterY - brickCenterY;
                    
                    if (Math.abs(dx / brick.getWidth()) > Math.abs(dy / brick.getHeight())) {
                        currentBall.reverseX();
                    } else {
                        currentBall.reverseY();
                    }
                    
                    break; // Only collide with one brick per frame
                }
            }
        }
    }
    
    /**
     * Resets the ball to starting position
     */
    private void resetBall() {
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        extraBalls.clear();
        gameRunning = false;
    }
    
    /**
     * Adds an extra ball to the game (used by ExtraBallStrategy)
     */
    public void addExtraBall(Ball extraBall) {
        extraBalls.add(extraBall);
    }
    
    /**
     * Gets the main ball reference
     */
    public Ball getBall() {
        return ball;
    }
    
    /**
     * Renders the game (separated from game logic)
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        // Enable anti-aliasing for smoother graphics
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Render game entities
        paddle.render(g2d);
        ball.render(g2d);
        
        // Render extra balls
        for (Ball extraBall : extraBalls) {
            extraBall.render(g2d);
        }
        
        // Render bricks
        for (Brick brick : bricks) {
            brick.render(g2d);
        }
        
        // Render HUD
        renderHUD(g2d);
        
        // Render game state messages
        if (!gameRunning && !gameOver && !levelComplete) {
            renderStartMessage(g2d);
        } else if (gameOver) {
            renderGameOver(g2d);
        } else if (levelComplete) {
            renderLevelComplete(g2d);
        }
    }
    
    /**
     * Renders the heads-up display
     */
    private void renderHUD(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Level: " + level, WIDTH / 2 - 40, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }
    
    /**
     * Renders the start message
     */
    private void renderStartMessage(Graphics2D g) {
        g.setColor(new Color(255, 255, 255, 200));
        g.setFont(new Font("Arial", Font.BOLD, 24));
        String message = "Press SPACE to Start";
        int messageWidth = g.getFontMetrics().stringWidth(message);
        g.drawString(message, WIDTH / 2 - messageWidth / 2, HEIGHT / 2);
    }
    
    /**
     * Renders the game over screen
     */
    private void renderGameOver(Graphics2D g) {
        g.setColor(new Color(255, 50, 50, 220));
        g.setFont(new Font("Arial", Font.BOLD, 48));
        String message = "GAME OVER";
        int messageWidth = g.getFontMetrics().stringWidth(message);
        g.drawString(message, WIDTH / 2 - messageWidth / 2, HEIGHT / 2 - 30);
        
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.setColor(Color.WHITE);
        String scoreMsg = "Final Score: " + score;
        int scoreWidth = g.getFontMetrics().stringWidth(scoreMsg);
        g.drawString(scoreMsg, WIDTH / 2 - scoreWidth / 2, HEIGHT / 2 + 20);
        
        String restartMsg = "Press R to Restart";
        int restartWidth = g.getFontMetrics().stringWidth(restartMsg);
        g.drawString(restartMsg, WIDTH / 2 - restartWidth / 2, HEIGHT / 2 + 50);
    }
    
    /**
     * Renders the level complete screen
     */
    private void renderLevelComplete(Graphics2D g) {
        g.setColor(new Color(50, 255, 50, 220));
        g.setFont(new Font("Arial", Font.BOLD, 48));
        String message = "LEVEL COMPLETE!";
        int messageWidth = g.getFontMetrics().stringWidth(message);
        g.drawString(message, WIDTH / 2 - messageWidth / 2, HEIGHT / 2 - 30);
        
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.setColor(Color.WHITE);
        String nextMsg = "Press SPACE for Next Level";
        int nextWidth = g.getFontMetrics().stringWidth(nextMsg);
        g.drawString(nextMsg, WIDTH / 2 - nextWidth / 2, HEIGHT / 2 + 20);
    }
    
    // KeyListener implementation for smooth keyboard input
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        
        if (key == KeyEvent.VK_LEFT) {
            leftPressed = true;
        }
        if (key == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }
        if (key == KeyEvent.VK_SPACE) {
            if (!gameRunning && !gameOver) {
                if (levelComplete) {
                    level++;
                    levelComplete = false;
                    paddle.reset();
                    resetBall();
                    generateLevel(level);
                }
                gameRunning = true;
            }
        }
        if (key == KeyEvent.VK_R && gameOver) {
            initGame();
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        
        if (key == KeyEvent.VK_LEFT) {
            leftPressed = false;
        }
        if (key == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
    }
    
    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }
    
    /**
     * Main entry point
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Brick Breaker - Strategy Pattern Demo");
            BrickBreakerGame game = new BrickBreakerGame();
            
            frame.add(game);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            frame.setVisible(true);
        });
    }
}
