import bagel.Image;
import bagel.util.Point;
import bagel.util.Vector2;

import java.util.ArrayList;

/**
 * Boss enemy that moves along a route and drops a key when defeated
 */
public class KeyBulletKin extends Enemy {

    private double speed;
    private ArrayList<Point> routes;
    private int currentRouteIndex = 0;

    /**
     * Constructs a Key Bullet Kin with a route that it moves along
     * @param position The starting position
     * @param routes List of points defining the patrol route
     */
    public KeyBulletKin(Point position, ArrayList<Point> routes) {
        super(position);
        image = new Image("res/key_bullet_kin.png");
        health = Integer.parseInt(ShadowDungeon.getGameProps().getProperty("keyBulletKinHealth"));
        speed = Double.parseDouble(ShadowDungeon.getGameProps().getProperty("keyBulletKinSpeed"));
        this.routes = routes;
    }

    /**
     * Updates the enemy's movement along its route and checks player collision
     * @param player The player to check collision with
     */
    public void update(Player player) {
        if (hasCollidedWith(player)) {
            player.receiveDamage(damageOnCollisionPerFrame);
        }

        Point target = routes.get(currentRouteIndex);
        Vector2 direction = target.asVector().sub(position.asVector());
        double distance = direction.length();

        // move to the next route index
        if (distance <= speed) {
            position = target;
            currentRouteIndex = (currentRouteIndex + 1) % routes.size();
        } else { // move towards the next route index
            position = position.asVector().add(direction.normalised().mul(speed)).asPoint();
        }
    }

    /**
     * Drops a key at this enemy's position when defeated
     * @return A new Key if enemy is dead, null otherwise
     */
    public Key dropKey() {
        if (dead) {
            return new Key(position);
        }
        return null;
    }
}
