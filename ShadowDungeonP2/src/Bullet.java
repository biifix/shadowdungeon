import bagel.Image;
import bagel.util.Point;

/**
 * Bullet projectile fired by the player
 */
public class Bullet extends Projectile {

    /**
     * Constructs a bullet with specified damage
     * @param position The starting position
     * @param target The target position to aim at
     * @param damage The damage this bullet deals
     */
    public Bullet(Point position, Point target, int damage) {
        super(position, target);
        image = new Image("res/bullet.png");
        speed = Double.parseDouble(ShadowDungeon.getGameProps().getProperty("bulletSpeed"));
        direction = direction.mul(speed);
        this.damage = damage;
    }
}
