import java.util.ArrayList;

/**
 * Interface for game objects that act as obstacles, blocking player movement and/or projectiles
 */
public interface Obstacle {

    /**
     * Updates the obstacle and handles collisions with player and projectiles
     * @param player The player to check collision with
     * @param playerProjectiles List of player projectiles to check collision with
     * @param enemyProjectiles List of enemy projectiles to check collision with
     */
    void update(Player player, ArrayList<Projectile> playerProjectiles, ArrayList<Projectile> enemyProjectiles);

}
