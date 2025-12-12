import bagel.Image;
import bagel.util.Point;

/**
 * Hazard that applies damage for as long as the player is on it
 */
public class River extends GameObject {

    private final double damagePerFrame;

    /**
     * Constructs a river at the specified position
     * @param position The position of the river
     */
    public River(Point position) {
        super(position);
        this.image = new Image("res/river.png");
        damagePerFrame = Double.parseDouble(ShadowDungeon.getGameProps().getProperty("riverDamagePerFrame"));
    }

    /**
     * Updates river and applies damage to player if standing on it
     * Marine characters are immune to river damage
     * @param player The player to check and damage
     */
    public void update(Player player) {
        if (hasCollidedWith(player)) {
            Character character = player.getCharacter();
            // immune to river damamge for marine
            if (!(character instanceof Marine)) {
                player.receiveDamage(damagePerFrame);
            }
        }
    }

    /**
     * Checks if player is colliding with this river
     * @param player The player to check
     * @return true if colliding, false otherwise
     */
    public boolean hasCollidedWith(Player player) {
        return image.getBoundingBoxAt(position).intersects(player.getImage().getBoundingBoxAt(player.getPosition()));
    }
}