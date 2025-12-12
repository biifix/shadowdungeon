import bagel.Image;

/**
 * Robot character that earns bonus coins from defeating enemies
 */
public class Robot extends Character{

    private static final int EXTRA_COIN = Integer.parseInt(ShadowDungeon.getGameProps().getProperty("robotExtraCoin"));

    private static final Image RIGHT_IMAGE = new Image("res/robot_right.png");
    private static final Image LEFT_IMAGE = new Image("res/robot_left.png");

    /**
     * Constructs a Robot character with the specified weapon
     * @param weapon The weapon to equip
     */
    public Robot(Weapon weapon) {
        super(weapon);
    }

    /**
     * Gets the appropriate image based on facing direction
     * @param faceLeft true if facing left, false if facing right
     * @return The character image
     */
    public Image getImage(boolean faceLeft) {
        if (faceLeft) {
            return LEFT_IMAGE;
        } else {
            return RIGHT_IMAGE;
        }
    }

    /**
     * Gets the bonus coin amount Robot earns per enemy kill
     * @return The extra coin value
     */
    public int getExtraCoin() {
        return EXTRA_COIN;
    }
}
