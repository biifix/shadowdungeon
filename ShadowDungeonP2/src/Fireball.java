import bagel.util.Point;
import bagel.Image;

/**
 * Fireball projectile fired by hostile enemies
 */
public class Fireball extends Projectile {
    /**
     * Constructs a fireball traveling from position toward target
     * @param position The starting position
     * @param target The target position
     */
    public Fireball(Point position, Point target) {
        super(position, target);
        image = new Image("res/fireball.png");
        speed = Double.parseDouble(ShadowDungeon.getGameProps().getProperty("fireballSpeed"));
        direction = direction.mul(speed);
        damage = Integer.parseInt(ShadowDungeon.getGameProps().getProperty("fireballDamage"));
    }
}
