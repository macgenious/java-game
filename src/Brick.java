import java.awt.*;
import java.util.Random;

/**
 * Represents a brick in the Brick Breaker game.
 * Bricks can have different hit points and may drop power-ups when destroyed.
 */
public class Brick {
    private int x, y;
    private int width, height;
    private int hitPoints;
    private boolean destroyed;
    private Color color;
    private PowerUpStrategy powerUpDrop; // May be null
    
    private static final Random random = new Random();
    
    public Brick(int x, int y, int width, int height, int hitPoints) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.hitPoints = hitPoints;
        this.destroyed = false;
        this.color = getColorByHitPoints(hitPoints);
        
        // 10% chance to drop a power-up
        if (random.nextInt(100) < 10) {
            this.powerUpDrop = getRandomPowerUp();
        }
    }
    
    /**
     * Determines brick color based on hit points
     */
    private Color getColorByHitPoints(int hp) {
        switch (hp) {
            case 1: return new Color(50, 200, 50);   // Green
            case 2: return new Color(255, 165, 0);   // Orange
            case 3: return new Color(255, 50, 50);   // Red
            default: return new Color(180, 50, 180); // Purple
        }
    }
    
    /**
     * Returns a random power-up strategy
     */
    private PowerUpStrategy getRandomPowerUp() {
        int choice = random.nextInt(3);
        switch (choice) {
            case 0: return new ExpandPaddleStrategy();
            case 1: return new IncreaseBallSpeedStrategy();
            case 2: return new ExtraBallStrategy();
            default: return null;
        }
    }
    
    /**
     * Handles a hit on this brick
     * @return true if brick was destroyed, false otherwise
     */
    public boolean hit() {
        if (destroyed) return false;
        
        hitPoints--;
        if (hitPoints <= 0) {
            destroyed = true;
            return true;
        }
        
        // Update color when damaged
        color = getColorByHitPoints(hitPoints);
        return false;
    }
    
    /**
     * Renders the brick on the graphics context
     */
    public void render(Graphics2D g) {
        if (destroyed) return;
        
        // Main brick body
        GradientPaint gradient = new GradientPaint(
            x, y, color,
            x, y + height, color.darker()
        );
        g.setPaint(gradient);
        g.fillRoundRect(x, y, width, height, 6, 6);
        
        // Border
        g.setColor(color.brighter());
        g.setStroke(new BasicStroke(2));
        g.drawRoundRect(x, y, width, height, 6, 6);
        
        // Power-up indicator
        if (powerUpDrop != null) {
            g.setColor(Color.YELLOW);
            g.fillOval(x + width/2 - 3, y + height/2 - 3, 6, 6);
        }
    }
    
    // Getters
    public boolean isDestroyed() { return destroyed; }
    public PowerUpStrategy getPowerUpDrop() { return powerUpDrop; }
    
    /**
     * Gets the brick's bounding rectangle for collision detection
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
    
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}
