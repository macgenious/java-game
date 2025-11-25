import java.awt.*;

/**
 * Represents the player-controlled paddle in the Brick Breaker game.
 * The paddle uses the Strategy Pattern to handle power-up effects.
 */
public class Paddle {
    private int x, y;
    private int width;
    private static final int HEIGHT = 12;
    private static final int BASE_WIDTH = 100;
    private static final int SPEED = 8;
    private int screenWidth;
    
    // Power-up strategy (Strategy Pattern)
    private PowerUpStrategy currentPowerUp;
    
    public Paddle(int screenWidth, int screenHeight) {
        this.screenWidth = screenWidth;
        this.width = BASE_WIDTH;
        this.x = (screenWidth - width) / 2;
        this.y = screenHeight - 50;
        this.currentPowerUp = null;
    }
    
    /**
     * Moves the paddle to the left
     */
    public void moveLeft() {
        x -= SPEED;
        if (x < 0) {
            x = 0;
        }
    }
    
    /**
     * Moves the paddle to the right
     */
    public void moveRight() {
        x += SPEED;
        if (x + width > screenWidth) {
            x = screenWidth - width;
        }
    }
    
    /**
     * Renders the paddle on the graphics context
     */
    public void render(Graphics2D g) {
        // Main paddle body
        GradientPaint gradient = new GradientPaint(
            x, y, new Color(0, 150, 255),
            x, y + HEIGHT, new Color(0, 100, 200)
        );
        g.setPaint(gradient);
        g.fillRoundRect(x, y, width, HEIGHT, 8, 8);
        
        // Border
        g.setColor(new Color(100, 200, 255));
        g.setStroke(new BasicStroke(2));
        g.drawRoundRect(x, y, width, HEIGHT, 8, 8);
    }
    
    /**
     * Applies a power-up strategy to the paddle (Strategy Pattern)
     * This method demonstrates the Strategy Pattern by delegating the power-up
     * logic to the strategy object rather than hardcoding it in the Paddle class.
     */
    public void applyPowerUp(PowerUpStrategy strategy, BrickBreakerGame game) {
        this.currentPowerUp = strategy;
        strategy.applyPowerUp(this, game);
    }
    
    /**
     * Expands the paddle width (used by ExpandPaddleStrategy)
     */
    public void expandWidth(int amount) {
        width += amount;
        // Ensure paddle doesn't go off-screen
        if (x + width > screenWidth) {
            x = screenWidth - width;
        }
    }
    
    /**
     * Contracts the paddle width (reverses expansion)
     */
    public void contractWidth(int amount) {
        width -= amount;
        if (width < BASE_WIDTH) {
            width = BASE_WIDTH;
        }
    }
    
    /**
     * Resets the paddle to its base state
     */
    public void reset() {
        this.width = BASE_WIDTH;
        this.x = (screenWidth - width) / 2;
    }
    
    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return HEIGHT; }
    
    /**
     * Gets the paddle's bounding rectangle for collision detection
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, HEIGHT);
    }
}
