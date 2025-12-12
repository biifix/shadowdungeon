import bagel.Image;
import bagel.Input;
import bagel.Keys;
import bagel.util.Point;

/**
 * Chest that can be unlocked by the player to earn coins
 */
public class TreasureBox extends GameObject {
    private final double coinValue;
    private boolean active = true;

    /**
     * Constructs a treasure box with specified coin value
     * @param position The position of the treasure box
     * @param coinValue The number of coins contained in this box
     */
    public TreasureBox(Point position, double coinValue) {
        super(position);
        this.coinValue = coinValue;
        this.image = new Image("res/treasure_box.png");
    }

    /**
     * Updates treasure box and opens if player presses K with a key
     * @param input The input handler for key presses
     * @param player The player to check collision and keys
     */
    public void update(Input input, Player player) {
        if (hasCollidedWith(player) && input.wasPressed(Keys.K) && player.getKeys() > 0) {
            player.earnCoins(coinValue);
            player.useKey();
            active = false;
        }
    }

    /**
     * Checks if treasure box is still active (not opened)
     * @return true if active, false if already opened
     */
    public boolean isActive() {
        return active;
    }
}