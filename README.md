# Brick Breaker Game - Strategy Pattern Implementation

A complete, compilable Java Swing-based Brick Breaker game demonstrating the **Strategy Design Pattern** for power-up management.

## Features

### ✅ Strategy Design Pattern
- **PowerUpStrategy** interface with three concrete implementations:
  - `ExpandPaddleStrategy` - Temporarily increases paddle width
  - `IncreaseBallSpeedStrategy` - Permanently increases ball speed for the level
  - `ExtraBallStrategy` - Spawns an additional ball
- Power-ups are delegated to strategy objects at runtime via `paddle.applyPowerUp(strategy, game)`

### 🎮 Game Mechanics
- **Controls**: Left/Right Arrow keys for paddle movement
- **Procedural Level Generation**: Four different patterns (pyramid, checkerboard, diamond, grid) that alternate and increase in difficulty
- **Collision Detection**: Precise ball-paddle-brick collision with angle-based ball reflection
- **Scoring System**: Score persists across levels with level-based multipliers
- **Multiple Lives**: Start with 3 lives
- **Progressive Difficulty**: Brick hit points and patterns increase with each level

### 🏗️ Architecture
- **Separated Concerns**: Game logic (`update()`) is separated from rendering (`paintComponent()`)
- **60 FPS Game Loop**: Uses Swing Timer for consistent frame updates
- **OOP Principles**: Each entity (Ball, Paddle, Brick) is a well-encapsulated class
- **KeyListener**: Smooth keyboard input handling with state tracking

## How to Compile and Run

```bash
# Navigate to the src directory
cd src

# Compile all Java files
javac *.java

# Run the game
java BrickBreakerGame
```

## How to Play

1. **Start**: Press **SPACE** to launch the ball
2. **Move Paddle**: Use **LEFT** and **RIGHT** arrow keys
3. **Power-ups**: Destroy bricks marked with yellow dots to collect power-ups
4. **Next Level**: Complete all bricks and press **SPACE** to advance
5. **Restart**: If you lose all lives, press **R** to restart

## Strategy Pattern Integration

The Strategy Pattern is implemented in the power-up system:

```java
// Interface defines the contract
public interface PowerUpStrategy {
    void applyPowerUp(Paddle paddle, BrickBreakerGame game);
    String getName();
    int getDuration();
}

// Paddle delegates to strategy objects
public void applyPowerUp(PowerUpStrategy strategy, BrickBreakerGame game) {
    this.currentPowerUp = strategy;
    strategy.applyPowerUp(this, game);  // Delegation to strategy
}

// Game uses strategy when brick is destroyed
PowerUpStrategy powerUp = brick.getPowerUpDrop();
if (powerUp != null) {
    paddle.applyPowerUp(powerUp, this);  // Runtime polymorphism
}
```

## File Structure

```
src/
├── PowerUpStrategy.java          # Strategy interface
├── ExpandPaddleStrategy.java     # Concrete strategy #1
├── IncreaseBallSpeedStrategy.java # Concrete strategy #2
├── ExtraBallStrategy.java        # Concrete strategy #3
├── Ball.java                     # Ball entity with physics
├── Paddle.java                   # Paddle entity with strategy integration
├── Brick.java                    # Brick entity with power-up drops
└── BrickBreakerGame.java         # Main game class with game loop
```

## Procedural Level Generation

Levels are generated algorithmically with four patterns:
- **Level 1, 5, 9...**: Pyramid pattern
- **Level 2, 6, 10...**: Checkerboard pattern
- **Level 3, 7, 11...**: Diamond pattern
- **Level 4, 8, 12...**: Grid with random holes

Difficulty increases by:
- More rows of bricks
- Higher brick hit points (up to 4 hits required)
- Faster base speed requirements

---

**Author**: Senior Java Game Developer  
**Design Pattern**: Strategy Pattern for Runtime Power-Up Behavior  
**Framework**: Java Swing
