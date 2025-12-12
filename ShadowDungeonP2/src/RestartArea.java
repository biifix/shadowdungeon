import bagel.Image;
import bagel.Input;
import bagel.Keys;
import bagel.util.Point;

/**
 * Area in Prep or End Room where the player can trigger a game reset by pressing ENTER
 */
public class RestartArea extends GameObject {

    /**
     * Constructs a restart area at the specified position
     * @param position The position of the restart area
     */
    public RestartArea(Point position) {
        super(position);
        this.image = new Image("res/restart_area.png");
    }

    /**
     * Updates restart area and resets the game if player presses ENTER while on it
     * @param input The input handler for key presses
     * @param player The player to check collision with
     */
    public void update(Input input, Player player) {
        if (hasCollidedWith(player) && input.wasPressed(Keys.ENTER)) {
            ShadowDungeon.resetGameState(ShadowDungeon.getGameProps());
        }
    }

}
