import bagel.Image;

/**
 * Abstract base class for player character types (Robot, Marine)
 */
public abstract class Character {

    protected Weapon weapon;

    /**
     * Constructs a character with the specified weapon
     * @param weapon The weapon to equip, or null for default weapon
     */
    public Character(Weapon weapon) {
        if (weapon == null) {
            this.weapon = new Weapon();
        } else {
            this.weapon = weapon;
        }
    }

    /**
     * Gets the character's image based on facing direction
     * @param faceLeft true if facing left, false if facing right
     * @return The character image
     */
    public abstract Image getImage(boolean faceLeft);

    /**
     * Gets the character's weapon
     * @return The weapon
     */
    public Weapon getWeapon() {
        return weapon;
    }
}
