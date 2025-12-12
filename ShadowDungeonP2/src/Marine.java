import bagel.Image;

/**
 * Marine character that has immunity to river damage
 */
public class Marine extends Character {

    private static final boolean RIVER_IMMUNITY = true;

    private static final Image RIGHT_IMAGE = new Image("res/marine_right.png");
    private static final Image LEFT_IMAGE = new Image("res/marine_left.png");

    /**
     * Constructs a Marine character with the specified weapon
     * @param weapon The weapon to equip
     */
    public Marine(Weapon weapon) {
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
}
