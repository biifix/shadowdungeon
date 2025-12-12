import bagel.util.Point;

/**
 * Weapon that player uses to shoot bullets with upgradeable damage levels
 */
public class Weapon {

    private WeaponLevel weaponLevel;
    private static final int BULLET_FREQ = Integer.parseInt(ShadowDungeon.getGameProps().getProperty("bulletFreq"));
    private int numFramesSinceLastShot;

    /**
     * Constructs a weapon at standard level
     */
    public Weapon() {
        weaponLevel = WeaponLevel.STANDARD;
    }

    /**
     * Gets the current weapon level
     * @return The weapon level
     */
    public WeaponLevel getWeaponLevel() {
        return weaponLevel;
    }

    /**
     * Upgrades weapon to the next level
     */
    public void upgradeWeapon() {
        weaponLevel = weaponLevel.getNextLevel();
    }

    /**
     * Attempts to shoot a bullet if enough frames have passed
     * @param position The position to shoot from
     * @param target The target position to aim at
     * @return A new Bullet if ready to shoot, null otherwise
     */
    public Bullet shoot(Point position, Point target) {

        if (numFramesSinceLastShot >= BULLET_FREQ) {
            numFramesSinceLastShot = 0;
            return new Bullet(position, target, weaponLevel.getDamage());
        }
        return null;
    }

    /**
     * Updates the frame counter for shooting cooldown
     */
    public void update() {
        numFramesSinceLastShot++;
    }

}
