import bagel.util.Point;


/**
 * Abstract class for all hostile enemy types in the game.
 * Handles hostile enemy features including coin, attack speed, and shooting.
 */
public abstract class HostileEnemy extends Enemy {

    protected int coin;
    protected int attackSpeed;
    protected int numFramesSinceLastShot;

    /**
     * Constructs a hostile enemy at the specified position
     * @param position The position where the hostile enemy is spawned
     */
    public HostileEnemy(Point position) {
        super(position);
        numFramesSinceLastShot = 0;
    }
    
    /**
     * Shoots a fireball towards the target position if attack cooldown is ready
     * @param target The target position to shoot at
     * @return A new Fireball if ready to shoot, null otherwise
     */
    public Fireball shoot(Point target) {
        if (numFramesSinceLastShot == attackSpeed) {
            numFramesSinceLastShot = 0;
            return new Fireball(position, target);
        }
        return null;
    }

    /**
     * Update the number of frames since the last shot and shoot if ready
     * @param player the player
     * @return the fireball
     */
    public Fireball updateAndShoot(Player player) {
        Fireball fireball = shoot(player.getPosition());
        numFramesSinceLastShot++;
        return fireball;
    }

    /**
     * Get the coin reward for defeating the enemy
     * @return the coin reward
     */
    public int getCoin() {
        return coin;
    }
}
