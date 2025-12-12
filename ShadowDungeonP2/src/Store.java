import bagel.Image;
import bagel.util.Point;
import bagel.Input;
import bagel.Keys;

/**
 * Shop interface that appears when the game is paused, allowing players to purchase weapon upgrades and healing
 */
public class Store extends GameObject {

    /**
     * Constructs a store at the specified position
     * @param position The position of the store
     */
    public Store(Point position) {
        super(position);
        image = new Image("res/store.png");
    }

    /**
     * Updates the store and handles player purchases
     * P key unpauses the game, L key purchases weapon upgrade, E key purchases health
     * @param input The input handler for purchase keys
     * @param player The player making purchases
     */
    public void update(Input input, Player player) {

        // unpause 
        if (input.wasPressed(Keys.P)) {
            ShadowDungeon.setPaused(false);
        }

        // upgrade weapon
        if (input.wasPressed(Keys.L)) {
            player.upgradeWeapon(Integer.parseInt(ShadowDungeon.getGameProps().getProperty("weaponPurchase")));
        }

        // heal
        if (input.wasPressed(Keys.E)) {
            player.storeHeal(Integer.parseInt(ShadowDungeon.getGameProps().getProperty("healthPurchase")), 
            Integer.parseInt(ShadowDungeon.getGameProps().getProperty("healthBonus")));

        }
    }
}
