import bagel.Input;
import bagel.Keys;

import java.util.Map;
import java.util.Properties;

/**
 * Starting room where the player spawns and selects their character before entering the dungeon
 * Contains a door that unlocks after character selection and a restart area
 */
public class PrepRoom extends Room {
    private Door door;
    private RestartArea restartArea;

    /**
     * Initializes the door and restart area from game properties configuration
     * @param gameProperties The properties file containing entity positions for this room
     */
    @Override
    public void initEntities(Properties gameProperties) {
        // find the configuration of game objects for this room
        for (Map.Entry<Object, Object> entry: gameProperties.entrySet()) {
            String roomSuffix = String.format(".%s", ShadowDungeon.PREP_ROOM_NAME);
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
     * Updates the prep room including door state, restart area, and character selection
     * Unlocks the door when player presses R for Robot or M for Marine
     * @param input The input handler for character selection keys
     */
    @Override
    public void update(Input input) {
        // update all game objects in this room
        door.update(player, player.getPlayerProjectiles(), null);
        if (stopUpdatingEarlyIfNeeded()) {
            return;
        }

        restartArea.update(input, player);

        if (player != null) {
            player.update(input);
        }

        // door unlock mechanism
        if (input.wasPressed(Keys.R) || input.wasPressed(Keys.M)) {

            // choose character
            Weapon weapon = null;
            if (player.getCharacter() != null) {
                weapon = player.getCharacter().weapon;
            }

            if (input.wasPressed(Keys.R)) {
                player.setCharacter(new Robot(weapon));
            } else if (input.wasPressed(Keys.M)) {
                player.setCharacter(new Marine(weapon));
            }
            if (!findDoor().isUnlocked()) {
                findDoor().unlock(false);
            }
        }
    }

    /**
     * Gets the door in this prep room
     * @return The door
     */
    public Door findDoor() {
        return door;
    }

    /**
     * Gets the door in this prep room by destination
     * @return The door
     */
    public Door findDoorByDestination() {
        return door;
    }

    /**
     * Draws all entities in the prep room including start messages, door, restart area, and player
     */
    @Override
    public void draw() {
        // draw all game objects in this room
        UserInterface.drawStartMessages();

        door.draw();
        restartArea.draw();

        if (player != null) {
            player.draw();
        }
    }
}
