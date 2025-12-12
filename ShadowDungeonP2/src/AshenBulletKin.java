import bagel.util.Point;
import bagel.Image;

/**
 * Ashen Bullet Kin enemy type with higher health and coin rewards than regular Bullet Kin
 */
public class AshenBulletKin extends HostileEnemy {
    /**
     * Constructs an Ashen Bullet Kin at the specified position with properties loaded from configuration
     * @param position The position where the enemy spawns
     */
    public AshenBulletKin(Point position) {
        super(position);
        image = new Image("res/ashen_bullet_kin.png");
        health = Integer.parseInt(ShadowDungeon.getGameProps().getProperty("ashenBulletKinHealth"));
        coin = Integer.parseInt(ShadowDungeon.getGameProps().getProperty("ashenBulletKinCoin"));
        attackSpeed = Integer.parseInt(ShadowDungeon.getGameProps().getProperty("ashenBulletKinShootFrequency"));
        numFramesSinceLastShot = attackSpeed;
    }

}
