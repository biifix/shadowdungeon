import bagel.Image;
import bagel.util.Point;
import java.util.ArrayList;

/**
 * Obstacle that blocks the player from moving through it
 */
public class Wall extends GameObject implements Obstacle {

    /**
     * Constructs a wall at the specified position
     * @param position The position of the wall
     */
    public Wall(Point position) {
        super(position);
        this.image = new Image("res/wall.png");
    }

    /**
     * Updates wall and blocks player movement and all projectiles
     * @param player The player to check collision with
     * @param playerProjectiles Player projectiles to block
     * @param enemyProjectiles Enemy projectiles to block
     */
    @Override
    public void update(Player player, ArrayList<Projectile> playerProjectiles, ArrayList<Projectile> enemyProjectiles) {
        if (hasCollidedWith(player)) {
            // set the player to its position prior to attempting to move through this wall
            player.move(player.getPrevPosition().x, player.getPrevPosition().y);
        }

        // Check collision with player projectiles
        for (Projectile projectile : playerProjectiles) {
            if (hasCollidedWith(projectile)) {
                projectile.setOffScreen();
            }
        }

        // Check collision with enemy projectiles
        for (Projectile projectile : enemyProjectiles) {
            if (hasCollidedWith(projectile)) {
                projectile.setOffScreen();
            }
        }
    }
}