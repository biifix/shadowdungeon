import bagel.Input;
import bagel.Keys;

import java.util.Map;
import java.util.Properties;

/**
 * Final room where the game ends when the player either completes all battle rooms or dies
 * Displays victory or game over messages and provides restart functionality
 */
public class EndRoom extends Room {
    private Door door;
    private RestartArea restartArea;
    private boolean isGameOver = false;

    /**
     * Initializes the door and restart area from game properties configuration
     * @param gameProperties The properties file containing entity positions for this room
     */
    @Override
    public void initEntities(Properties gameProperties) {
        // find the configuration of game objects for this room
        for (Map.Entry<Object, Object> entry: gameProperties.entrySet()) {
            String roomSuffix = String.format(".%s", ShadowDungeon.END_ROOM_NAME);
            if (entry.getKey().toString().contains(roomSuffix)) {
                String objectType = entry.getKey().toString().substring(0, entry.getKey().toString().length() - roomSuffix.length());
                String propertyValue = entry.getValue().toString();

                switch (objectType) {
                    case "door":
                        String[] coordinates = propertyValue.split(",");
                        door = new Door(IOUtils.parseCoords(propertyValue), coordinates[2]);
                        break;
                    case "restartarea":
                        restartArea = new RestartArea(IOUtils.parseCoords(propertyValue));
                        break;
                    default:
                }
            }
        }
    }

    /**
     * Updates the end room including door locking for game over state, restart area, and player
     * Locks the door if the player reached this room by dying
     * @param input The input handler for restart functionality
     */
    @Override
    public void update(Input input) {
        // door should be locked if player got to this room by dying
        if (isGameOver) {
            findDoor().lock();
        }

        // update all game objects in this room
        door.update(player, player.getPlayerProjectiles(), null);
        if (stopUpdatingEarlyIfNeeded()) {
            return;
        }

        restartArea.update(input, player);

        if (player != null) {
            player.update(input);
        }
    }

    /**
     * Gets the door in this end room
     * @return The door
     */
    public Door findDoor() {
        return door;
    }

    /**
     * Gets the door in this end room by destination
     * @return The door
     */
    public Door findDoorByDestination() {
        return door;
    }

    /**
     * Sets the game over state indicating the player died
     */
    public void isGameOver() {
        isGameOver = true;
    }

    /**
     * Draws all entities in the end room including end messages, door, restart area, and player
     */
    @Override
    public void draw() {
        // draw all game objects in this room
        UserInterface.drawEndMessage(!isGameOver);

        door.draw();
        restartArea.draw();

        if (player != null) {
            player.draw();
        }
    }
}
