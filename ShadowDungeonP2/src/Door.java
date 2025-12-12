import bagel.Image;
import bagel.util.Point;
import java.util.ArrayList;

/**
 * Door which can be locked or unlocked, allows the player to move to the room it's connected to
 */
public class Door extends GameObject implements Obstacle {
    /** The name of the room this door leads to */
    public final String toRoomName;
    /** The battle room this door belongs to, only set if this door is inside a Battle Room */
    public BattleRoom battleRoom;
    private boolean unlocked = false;
    private boolean justEntered = false; // when the player only just entered this door's room
    private boolean shouldLockAgain = false;

    private static final Image LOCKED = new Image("res/locked_door.png");
    private static final Image UNLOCKED = new Image("res/unlocked_door.png");

    /**
     * Constructs a door connecting to another room
     * @param position The position of the door
     * @param toRoomName The name of the room this door leads to
     */
    public Door(Point position, String toRoomName) {
        super(position);
        this.image = LOCKED;
        this.toRoomName = toRoomName;
    }

    /**
     * Constructs a door for a battle room
     * @param position The position of the door
     * @param toRoomName The name of the room this door leads to
     * @param battleRoom The battle room this door belongs to
     */
    public Door(Point position, String toRoomName, BattleRoom battleRoom) {
        super(position);
        this.image = LOCKED;
        this.toRoomName = toRoomName;
        this.battleRoom = battleRoom;
    }

    /**
     * Updates door state, handles player collision and room transitions
     * @param player The player to check collision with
     * @param playerProjectiles Player projectiles to block when locked
     * @param enemyProjectiles Enemy projectiles to block when locked
     */
    @Override
    public void update(Player player, ArrayList<Projectile> playerProjectiles, ArrayList<Projectile> enemyProjectiles) {
        if (hasCollidedWith(player)) {
            onCollideWith(player);
        } else {
            onNoLongerCollide();
        }

        // Only block projectiles when door is locked
        if (!unlocked) {
            // Check collision with player projectiles
            if (playerProjectiles != null) {
                for (Projectile projectile : playerProjectiles) {
                    if (hasCollidedWith(projectile)) {
                        projectile.setOffScreen();
                    }
                }
            }

            // Check collision with enemy projectiles
            if (enemyProjectiles != null) {
                for (Projectile projectile : enemyProjectiles) {
                    if (hasCollidedWith(projectile)) {
                        projectile.setOffScreen();
                    }
                }
            }
        }
    }

    /**
     * Unlocks the door allowing player to pass through
     * @param justEntered true if player just entered through this door
     */
    public void unlock(boolean justEntered) {
        unlocked = true;
        image = UNLOCKED;
        this.justEntered = justEntered;
    }


    private void onCollideWith(Player player) {
        // when the player only just entered this door's room, overlapping with the unlocked door shouldn't trigger room transition
        if (unlocked && !justEntered) {
            ShadowDungeon.changeRoom(toRoomName);
        }
        if (!unlocked) {
            player.move(player.getPrevPosition().x, player.getPrevPosition().y);
        }
    }

    private void onNoLongerCollide() {
        // when the player only just moved away from the unlocked door after walking through it
        if (unlocked && justEntered) {
            justEntered = false;

            // Battle Room activation conditions
            if (shouldLockAgain && battleRoom != null && !battleRoom.isComplete()) {
                unlocked = false;
                image = LOCKED;
                battleRoom.activateEnemies();
            }
        }
    }

    /**
     * Locks the door preventing player from passing
     */
    public void lock() {
        unlocked = false;
        image = LOCKED;
    }

    /**
     * Checks if door is unlocked
     * @return true if unlocked, false if locked
     */
    public boolean isUnlocked() {
        return unlocked;
    }

    /**
     * Sets this door to lock again after player enters battle room
     */
    public void setShouldLockAgain() {
        this.shouldLockAgain = true;
    }
}
