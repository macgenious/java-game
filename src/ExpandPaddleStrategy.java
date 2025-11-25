/**
 * Concrete Strategy Implementation: Expand Paddle Power-Up
 * This strategy increases the width of the paddle, making it easier to catch the ball.
 * The effect is temporary and will revert after the specified duration.
 */
public class ExpandPaddleStrategy implements PowerUpStrategy {
    private static final int DURATION = 10000; // 10 seconds
    private static final int EXPANSION_AMOUNT = 40; // pixels to add to paddle width
    
    @Override
    public void applyPowerUp(Paddle paddle, BrickBreakerGame game) {
        paddle.expandWidth(EXPANSION_AMOUNT);
        
        // Schedule the revert operation
        new java.util.Timer().schedule(new java.util.TimerTask() {
            @Override
            public void run() {
                paddle.contractWidth(EXPANSION_AMOUNT);
            }
        }, DURATION);
    }
    
    @Override
    public String getName() {
        return "Expand Paddle";
    }
    
    @Override
    public int getDuration() {
        return DURATION;
    }
}
