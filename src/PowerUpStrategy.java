/**
 * Strategy Design Pattern Interface for Power-Up Behaviors
 * This interface defines the contract for all power-up strategies in the game.
 * Each concrete implementation represents a different power-up effect that can
 * be applied to game entities at runtime.
 */
public interface PowerUpStrategy {
    /**
     * Applies the power-up effect to the game.
     * 
     * @param paddle The paddle object that may be affected by the power-up
     * @param game The main game instance for accessing game state
     */
    void applyPowerUp(Paddle paddle, BrickBreakerGame game);
    
    /**
     * Gets the name/description of this power-up
     * 
     * @return String description of the power-up
     */
    String getName();
    
    /**
     * Gets the duration of the power-up effect in milliseconds
     * Returns 0 for permanent effects
     * 
     * @return Duration in milliseconds
     */
    int getDuration();
}
