import bagel.Input;
import bagel.Window;
import bagel.util.Point;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;

/**
 * Combat room with doors that are locked until the player defeats all enemies
 * Contains hostile enemies, obstacles, treasure boxes, and a key that drops when the boss is defeated
 */
public class BattleRoom extends Room {
    private Door primaryDoor;
    private Door secondaryDoor;
    private KeyBulletKin keyBulletKin;
    private ArrayList<TreasureBox> treasureBoxes;
    private ArrayList<Wall> walls;
    private ArrayList<River> rivers;
    
    private ArrayList<HostileEnemy> hostileEnemies;
    private ArrayList<Projectile> enemyProjectiles;
    private Table table;
    private Basket basket;
    private Key key;

    private boolean isComplete = false;
    private final String nextRoomName;
    private final String roomName;

    /**
     * Constructs a battle room connecting to the next room
     * @param roomName The name of this battle room
     * @param nextRoomName The name of the room to transition to when battle is complete
     */
    public BattleRoom(String roomName, String nextRoomName) {
        walls = new ArrayList<>();
        rivers = new ArrayList<>();
        treasureBoxes = new ArrayList<>();
        hostileEnemies = new ArrayList<>();
        enemyProjectiles = new ArrayList<>();
        this.roomName = roomName;
        this.nextRoomName = nextRoomName;
    }

    /**
     * Initializes all game entities from configuration including doors, enemies, obstacles, and treasure
     * @param gameProperties The properties file containing entity positions and configurations for this room
     */
    public void initEntities(Properties gameProperties) {
        // find the configuration of game objects for this room
        for (Map.Entry<Object, Object> entry: gameProperties.entrySet()) {
            String roomSuffix = String.format(".%s", roomName);

            if (entry.getKey().toString().contains(roomSuffix)) {
                String objectType = entry.getKey().toString()
                        .substring(0, entry.getKey().toString().length() - roomSuffix.length());
                String propertyValue = entry.getValue().toString();

                // ignore if the value is 0
                if (propertyValue.equals("0")) {
                    continue;
                }

                String[] coordinates;
                for (String coords: propertyValue.split(";")) {
                    switch (objectType) {
                        case "primarydoor":
                            coordinates = propertyValue.split(",");
                            primaryDoor = new Door(IOUtils.parseCoords(propertyValue), coordinates[2], this);
                            break;
                        case "secondarydoor":
                            coordinates = propertyValue.split(",");
                            secondaryDoor = new Door(IOUtils.parseCoords(propertyValue), coordinates[2], this);
                            break;
                        case "table":
                            table = new Table(IOUtils.parseCoords(propertyValue));
                            break;
                        case "basket":
                            basket = new Basket(IOUtils.parseCoords(propertyValue));
                            break;
                        case "keyBulletKin":
                            // Parse all route points from semicolon-separated coords
                            ArrayList<Point> routes = new ArrayList<>();
                            for (String routeCoord : propertyValue.split(";")) {
                                routes.add(IOUtils.parseCoords(routeCoord));
                            }
                            keyBulletKin = new KeyBulletKin(routes.get(0), routes);
                            break;
                        case "wall":
                            Wall wall = new Wall(IOUtils.parseCoords(coords));
                            walls.add(wall);
                            break;
                        case "treasurebox":
                            TreasureBox treasureBox = new TreasureBox(IOUtils.parseCoords(coords),
                                    Double.parseDouble(coords.split(",")[2]));
                            treasureBoxes.add(treasureBox);
                            break;
                        case "river":
                            River river = new River(IOUtils.parseCoords(coords));
                            rivers.add(river);
                            break;
                        case "bulletKin":
                            HostileEnemy bulletKin = new BulletKin(IOUtils.parseCoords(coords));
                            hostileEnemies.add(bulletKin);
                            break;
                        case "ashenBulletKin":
                            HostileEnemy ashenBulletKin = new AshenBulletKin(IOUtils.parseCoords(coords));
                            hostileEnemies.add(ashenBulletKin);
                            break;

                        default:
                    }
                }
            }
        }
    }

    /**
     * Updates all entities in the battle room including enemies, projectiles, obstacles, and player
     * Handles enemy defeat coin rewards, key drops, projectile collisions, and door unlocking when all enemies are defeated
     * @param input The input handler for player actions
     */
    public void update(Input input) {
        // update all active game objects in this room
        primaryDoor.update(player, player.getPlayerProjectiles(), enemyProjectiles);
        if (stopUpdatingEarlyIfNeeded()) {
            return;
        }

        secondaryDoor.update(player, player.getPlayerProjectiles(), enemyProjectiles);
        if (stopUpdatingEarlyIfNeeded()) {
            return;
        }

        if (keyBulletKin.isActive()) {
            keyBulletKin.update(player);
            keyBulletKin.update(player.getPlayerProjectiles());
        }

        // Check if KeyBulletKin just died and drop key
        if (keyBulletKin.isDead() && key == null) {
            key = keyBulletKin.dropKey();
        }

        // Update dropped key for collection
        if (key != null && !key.isActive()) {
            key.update(player);
        }

        for (HostileEnemy hostileEnemy: hostileEnemies) {
            if (hostileEnemy.isActive()) {
                Fireball fireball = hostileEnemy.updateAndShoot(player);
                if (fireball != null) {
                    enemyProjectiles.add(fireball);
                }
                hostileEnemy.update(player.getPlayerProjectiles());
                hostileEnemy.update(player);

                // Give coins to player when enemy is defeated
                if (hostileEnemy.isDead() && player != null) {
                    player.earnCoins(hostileEnemy.getCoin());
                    // Give bonus coins if player is Robot
                    if (player.getCharacter() instanceof Robot) {
                        player.earnCoins(((Robot) player.getCharacter()).getExtraCoin());
                    }
                }
            }
        }

        // update enemy projectiles
        Iterator<Projectile> iterator = enemyProjectiles.iterator();
        while (iterator.hasNext()) {
            Projectile projectile = iterator.next();
            projectile.update();

            // Check collision with player
            if (player != null && projectile.hasCollidedWith(player)) {
                player.receiveDamage(projectile.getDamage());
                iterator.remove();
                continue;
            }

            // Remove projectiles that go off-screen
            if (projectile.isOffScreen()) {
                iterator.remove();
            }
        }

        for (Wall wall: walls) {
            if (player != null) {
                wall.update(player, player.getPlayerProjectiles(), enemyProjectiles);
            }
        }

        for (River river: rivers) {
            river.update(player);
        }

        for (TreasureBox treasureBox: treasureBoxes) {
            if (treasureBox.isActive()) {
                treasureBox.update(input, player);
            }
        }

        // Update basket
        if (basket.isActive() && player != null) {
            basket.update(player, player.getPlayerProjectiles(), enemyProjectiles);
        }

        // Update table
        if (table.isActive() && player != null) {
            table.update(player, player.getPlayerProjectiles(), enemyProjectiles);
        }

        if (player != null) {
            player.update(input);
        }

        if (noMoreEnemies() && !isComplete()) {
            setComplete(true);
            unlockAllDoors();
        }
    }

    /**
     * Finds the door that leads to the specified room
     * @param roomName The name of the destination room
     * @return The door leading to that room
     */
    public Door findDoorByDestination(String roomName) {
        if (primaryDoor.toRoomName.equals(roomName)) {
            return primaryDoor;
        } else {
            return secondaryDoor;
        }
    }

    private void unlockAllDoors() {
        primaryDoor.unlock(false);
        secondaryDoor.unlock(false);
    }

    /**
     * Checks if this battle room is complete (all enemies defeated)
     * @return true if complete, false otherwise
     */
    public boolean isComplete() {
        return isComplete;
    }

    /**
     * Sets the completion status of this battle room
     * @param complete true to mark as complete, false otherwise
     */
    public void setComplete(boolean complete) {
        isComplete = complete;
    }

    /**
     * Activates all enemies in this battle room, causing them to start attacking
     */
    public void activateEnemies() {
        keyBulletKin.setActive(true);
        for (HostileEnemy hostileEnemy: hostileEnemies) {
            hostileEnemy.setActive(true);
        }
    }

    /**
     * Checks if all enemies in the battle room have been defeated
     * @return true if all enemies are dead, false if any enemies remain alive
     */
    public boolean noMoreEnemies() {
        for (HostileEnemy hostileEnemy: hostileEnemies) {
            if (!hostileEnemy.isDead()) {
                return false;
            }
        }
        return keyBulletKin.isDead();
    }

    /**
     * Draws all entities in the battle room including doors, enemies, projectiles, obstacles, items, and player
     */
    @Override
    public void draw() {
        // draw all active game objects in this room
        primaryDoor.draw();
        secondaryDoor.draw();

        for (HostileEnemy hostileEnemy: hostileEnemies) {
            if (hostileEnemy.isActive()) {
                hostileEnemy.draw();
            }
        }

        // draw enemy projectiles
        for (Projectile projectile: enemyProjectiles) {
            if (projectile.isOffScreen() == false) {
                projectile.draw();
            }
        }

        for (Wall wall: walls) {
            wall.draw();
        }

        for (River river: rivers) {
            river.draw();
        }

        for (TreasureBox treasureBox: treasureBoxes) {
            if (treasureBox.isActive()) {
                treasureBox.draw();
            }
        }

        if (basket.isActive()) {
            basket.draw();
        }
        if (table.isActive()) {
            table.draw();
        }

        // Draw dropped key
        if (key != null && !key.isActive()) {
            key.draw();
        }

        if (player != null) {
            player.draw();
        }

        // draw KeyBulletKin on top of everything
        if (keyBulletKin.isActive()) {
            keyBulletKin.draw();
        }
    }

    /**
     * Gets the list of active enemy projectiles in this battle room
     * @return The list of enemy projectiles
     */
    public ArrayList<Projectile> getEnemyProjectiles() {
        return enemyProjectiles;
    }

    /**
     * Signals that the current update should stop and clears both player and enemy projectiles
     */
    @Override
    public void stopCurrentUpdateCall() {
        super.stopCurrentUpdateCall();
        enemyProjectiles.clear();
    }
}
