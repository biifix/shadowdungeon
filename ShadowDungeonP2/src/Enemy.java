import bagel.util.Point;
import java.util.ArrayList;

/**
 * Abstract class for all enemy types in the game.
 * Handles enemy features including health, damage, and collision with player and projectiles.
 */
public abstract class Enemy extends GameObject {

    protected boolean active = false;
    protected boolean dead = false;
    protected int health;
    protected double damageOnCollisionPerFrame;

    /**
     * Constructs a new enemy at the specified position
     * Initializes collision damage from game properties
     * @param position The position where the enemy is spawned
     */
    public Enemy(Point position) {
        super(position);
        damageOnCollisionPerFrame = Double.parseDouble(ShadowDungeon.getGameProps().getProperty("riverDamagePerFrame"));
    }

    /**
     * Checks if the enemy is dead.
     * @return true if enemy health below zero, false otherwise
     */
    public boolean isDead() {
        return dead;
    }

    /**
     * Checks if the enemy is currently alive.
     * @return true if enemy is active, false otherwise
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Sets whether the enemy is active in battle.
     * @param active true to activate enemy, false to deactivate
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Applies damage to the enemy
     * If health reaches zero, marks enemy as dead and inactive.
     * @param damage The amount of damage to apply
     */
    public void receiveDamage(int damage) {
        health -= damage;
        if (health <= 0) {
            dead = true;
            active = false;
        }
    }

    /**
     * check collisions with player projectiles.
     * Damage enemy and removes projectile on collision.
     * @param playerProjectiles projectiles from player
     */
    public void update (ArrayList<Projectile> playerProjectiles) {
        for (Projectile projectile: playerProjectiles) {
            if (hasCollidedWith(projectile)) {
                receiveDamage(projectile.getDamage());
                projectile.setOffScreen();
            }
        }
    }

    /**
     * Updates enemy state by checking collision with player and applying continuous damage
     * @param player The player to check collision with
     */
    public void update(Player player) {
        if (hasCollidedWith(player)) {
            player.receiveDamage(damageOnCollisionPerFrame);
        }
    }
}
