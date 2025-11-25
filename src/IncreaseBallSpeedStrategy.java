/**
 * Concrete Strategy Implementation: Increase Ball Speed Power-Up
 * This strategy increases the ball's velocity, making the game more challenging.
 * The effect is permanent for the current level.
 */
public class IncreaseBallSpeedStrategy implements PowerUpStrategy {
    private static final double SPEED_MULTIPLIER = 1.5;
    
    @Override
    public void applyPowerUp(Paddle paddle, BrickBreakerGame game) {
        Ball ball = game.getBall();
        if (ball != null) {
            ball.increaseSpeed(SPEED_MULTIPLIER);
        }
    }
    
    @Override
    public String getName() {
        return "Speed Boost";
    }
    
    @Override
    public int getDuration() {
        return 0; // Permanent effect for the level
    }
}
