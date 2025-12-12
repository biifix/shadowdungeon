import bagel.Image;
import bagel.util.Point;

/**
 * Key item dropped by Key Bullet Kin that player can collect
 */
public class Key extends GameObject {

    private boolean active;

    /**
     * Constructs a key at the specified position
     * @param position The position where key is dropped
     */
    public Key(Point position) {
        super(position);
        image = new Image("res/key.png");
        active = false;
    }

    /**
     * Updates key state and checks for collection by player
     * @param player The player to check collision with
     */
    public void update(Player player) {
        if (active) {
            return;
        }

        // Check collision with player
        if (hasCollidedWith(player)) {
            player.collectKey();
            active = true;
        }
    }

    /**
     * Checks if key has been collected
     * @return true if collected, false otherwise
     */
    public boolean isActive() {
        return active;
    }
}
