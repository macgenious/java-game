import java.awt.*;

/**
 * Represents a ball in the Brick Breaker game.
 * Handles ball physics, movement, and collision responses.
 */
public class Ball {
    private double x, y;
    private double velocityX, velocityY;
    private static final int RADIUS = 8;
    private static final double BASE_SPEED = 4.0;
    private Color color;
    
    /**
     * Creates a new ball at the specified position with default velocity
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = BASE_SPEED;
        this.velocityY = -BASE_SPEED;
        this.color = Color.YELLOW;
    }
    
    /**
     * Creates a new ball with specified position and velocity
     */
    public Ball(double x, double y, double velocityX, double velocityY) {
        this.x = x;
        this.y = y;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.color = Color.CYAN;
    }
    
    /**
     * Updates the ball's position based on its velocity
     */
    public void update() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Renders the ball on the graphics context
     */
    public void render(Graphics2D g) {
        g.setColor(color);
        g.fillOval((int)(x - RADIUS), (int)(y - RADIUS), RADIUS * 2, RADIUS * 2);
        
        // Add glow effect
        g.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 100));
        g.fillOval((int)(x - RADIUS - 2), (int)(y - RADIUS - 2), RADIUS * 2 + 4, RADIUS * 2 + 4);
    }
    
    /**
     * Reverses the ball's horizontal direction
     */
    public void reverseX() {
        velocityX = -velocityX;
    }
    
    /**
     * Reverses the ball's vertical direction
     */
    public void reverseY() {
        velocityY = -velocityY;
    }
    
    /**
     * Increases the ball's speed by the specified multiplier
     */
    public void increaseSpeed(double multiplier) {
        velocityX *= multiplier;
        velocityY *= multiplier;
    }
    
    /**
     * Checks if the ball has fallen below the paddle (out of bounds)
     */
    public boolean isOutOfBounds(int screenHeight) {
        return y - RADIUS > screenHeight;
    }
    
    // Getters
    public double getX() { return x; }
    public double getY() { return y; }
    public double getVelocityX() { return velocityX; }
    public double getVelocityY() { return velocityY; }
    public int getRadius() { return RADIUS; }
    
    // Setters
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
    public void setVelocityX(double velocityX) { this.velocityX = velocityX; }
    public void setVelocityY(double velocityY) { this.velocityY = velocityY; }
}
