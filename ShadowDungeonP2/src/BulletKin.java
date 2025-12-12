import bagel.util.Point;
import bagel.Image;

/**
 * Bullet Kin enemy type that shoots fireballs at a regular frequency
 */
public class BulletKin extends HostileEnemy {
    /**
     * Constructs a Bullet Kin at the specified position
     * @param position The starting position
     */
    public BulletKin(Point position) {
        super(position);
        image = new Image("res/bullet_kin.png");
        health = Integer.parseInt(ShadowDungeon.getGameProps().getProperty("bulletKinHealth"));
        coin = Integer.parseInt(ShadowDungeon.getGameProps().getProperty("bulletKinCoin"));
        attackSpeed = Integer.parseInt(ShadowDungeon.getGameProps().getProperty("bulletKinShootFrequency"));
        numFramesSinceLastShot = attackSpeed;
    }

}

