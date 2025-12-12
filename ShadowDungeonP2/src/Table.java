import bagel.Image;
import bagel.util.Point;
import java.util.ArrayList;

/**
 * Obstacle that blocks player movement and can be destroyed by player bullets
 */
public class Table extends GameObject implements Obstacle {

    private boolean active;

    /**
     * Constructs a table at the specified position
     * @param position The position of the table
     */
    public Table(Point position) {
        super(position);
        this.image = new Image("res/table.png");
        active = true;
    }

    /**
     * Updates table state and checks collisions with player and projectiles
     * @param player The player to check collision with
     * @param playerProjectiles Player's projectiles that can destroy the table
     * @param enemyProjectiles Enemy projectiles that are blocked
     */
    @Override
    public void update(Player player, ArrayList<Projectile> playerProjectiles, ArrayList<Projectile> enemyProjectiles) {
        if (!active) {
            return;
        }

        // Player cannot move through table
        if (hasCollidedWith(player)) {
            player.move(player.getPrevPosition().x, player.getPrevPosition().y);
        }

        // Check collision with player projectiles
        if (playerProjectiles != null) {
            for (Projectile projectile : playerProjectiles) {
                if (hasCollidedWith(projectile)) {
                    // Destroy table, bullet disappears
                    active = false;
                    projectile.setOffScreen();
                    return;
                }
            }
        }

        // Check collision with enemy projectiles
        if (enemyProjectiles != null) {
            for (Projectile projectile : enemyProjectiles) {
                if (hasCollidedWith(projectile)) {
                    // Fireball is destroyed on contact
                    projectile.setOffScreen();
                }
            }
        }
    }

    /**
     * Checks if the table is still active (not destroyed)
     * @return true if active, false if destroyed
     */
    public boolean isActive() {
        return active;
    }
}
