/**
 * Concrete Strategy Implementation: Extra Ball Power-Up
 * This strategy adds an additional ball to the game, giving the player
 * more chances to hit bricks and avoid losing lives.
 */
public class ExtraBallStrategy implements PowerUpStrategy {
    
    @Override
    public void applyPowerUp(Paddle paddle, BrickBreakerGame game) {
        Ball currentBall = game.getBall();
        if (currentBall != null) {
            // Create a new ball at the same position but with a different angle
            Ball extraBall = new Ball(
                currentBall.getX(),
                currentBall.getY(),
                -currentBall.getVelocityX(), // Opposite horizontal direction
                currentBall.getVelocityY()
            );
            game.addExtraBall(extraBall);
        }
    }
    
    @Override
    public String getName() {
        return "Extra Ball";
    }
    
    @Override
    public int getDuration() {
        return 0; // Permanent effect (ball stays in play)
    }
}
