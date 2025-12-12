import bagel.Input;

import java.util.Properties;

/**
 * Abstract base class for all rooms in the game, managing player state and room transitions
 */
public abstract class Room {
    protected Player player;
    protected boolean stopCurrentUpdateCall = false; // this determines whether to prematurely stop the update execution

    /**
     * Initializes all game entities in this room from the game properties configuration file
     * @param gameProperties The properties containing entity positions and configuration
     */
    public abstract void initEntities(Properties gameProperties);

    /**
     * Updates all entities in this room based on player input
     * @param input The input handler for key presses
     */
    public abstract void update(Input input);

    /**
     * Draws all entities in this room to the screen
     */
    public abstract void draw();

    /**
     * Checks if the update loop should stop early due to room transition and performs cleanup
     * @return true if update should stop, false otherwise
     */
    public boolean stopUpdatingEarlyIfNeeded() {
        if (stopCurrentUpdateCall) {
            player = null;
            stopCurrentUpdateCall = false;
            return true;
        }
        return false;
    }

    /**
     * Sets the player for this room
     * @param player The player to set in this room
     */
    public void setPlayer(Player player) {
        this.player = player;
    }

    /**
     * Signals that the current update call should stop and clears all player projectiles
     */
    public void stopCurrentUpdateCall() {
        stopCurrentUpdateCall = true;
        if (player != null) {
            player.getPlayerProjectiles().clear();
        }
    }
}
