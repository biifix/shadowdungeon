import bagel.Image;
import bagel.util.Point;
import java.util.ArrayList;

/**
 * Basket that can be destroyed by the player to earn coins
 */
public class Basket extends GameObject implements Obstacle {

    private int basketCoin;
    private boolean active;

    /**
     * Constructor for Basket
     * @param position the position of the basket
     */
    public Basket(Point position) {
        super(position);
        image = new Image("res/basket.png");
        basketCoin = Integer.parseInt(ShadowDungeon.getGameProps().getProperty("basketCoin"));
        active = true;
    }

    /**
     * Update the basket
     * @param player the player
     * @param playerProjectiles the player projectiles
     * @param enemyProjectiles the enemy projectiles
     */
    @Override
    public void update(Player player, ArrayList<Projectile> playerProjectiles, ArrayList<Projectile> enemyProjectiles) {
        if (!active) {
            return;
        }

        // Player cannot move through basket
        if (hasCollidedWith(player)) {
            player.move(player.getPrevPosition().x, player.getPrevPosition().y);
        }
        
        // Check collision with player projectiles
        if (playerProjectiles != null) {
            for (Projectile projectile : playerProjectiles) {
                if (hasCollidedWith(projectile)) {
                    // Destroy basket, bullet disappears, player gains coins
                    active = false;
                    projectile.setOffScreen();
                    player.earnCoins(basketCoin);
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
     * Checks if the basket is still active (not destroyed)
     * @return true if active, false if destroyed
     */
    public boolean isActive() {
        return active;
    }
}
