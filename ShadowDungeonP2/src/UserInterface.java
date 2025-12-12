import bagel.Font;
import bagel.Image;
import bagel.Window;
import bagel.util.Point;

/**
 * Helper methods to display information for the player
 */
public class UserInterface {

    private static final Image ROBOT_SPRITE = new Image("res/robot_sprite.png");
    private static final Image MARINE_SPRITE = new Image("res/marine_sprite.png");

    /**
     * Draws the player's current stats including health, coins, keys, and weapon level on the screen
     * @param health The player's current health
     * @param coins The player's current coin count
     * @param keys The player's current key count
     * @param weaponLevel The player's current weapon level
     */
    public static void drawStats(double health, double coins, int keys, int weaponLevel) {
        int fontSize = Integer.parseInt(ShadowDungeon.getGameProps().getProperty("playerStats.fontSize"));
        drawData(String.format("%s %.1f", ShadowDungeon.getMessageProps().getProperty("healthDisplay"), health), fontSize,
                IOUtils.parseCoords(ShadowDungeon.getGameProps().getProperty("healthStat")));
        drawData(String.format("%s %.0f", ShadowDungeon.getMessageProps().getProperty("coinDisplay"), coins), fontSize,
                IOUtils.parseCoords(ShadowDungeon.getGameProps().getProperty("coinStat")));
        drawData(String.format("%s %d", ShadowDungeon.getMessageProps().getProperty("keyDisplay"), keys), fontSize,
                IOUtils.parseCoords(ShadowDungeon.getGameProps().getProperty("keyStat")));
        drawData(String.format("%s %d", ShadowDungeon.getMessageProps().getProperty("weaponDisplay"), weaponLevel), fontSize,
                IOUtils.parseCoords(ShadowDungeon.getGameProps().getProperty("weaponStat")));
    }

    /**
     * Draws the start screen messages including title, instructions, character selection, and character sprites
     */
    public static void drawStartMessages() {
        drawTextCentered("title", Integer.parseInt(ShadowDungeon.getGameProps().getProperty("title.fontSize")), Double.parseDouble(ShadowDungeon.getGameProps().getProperty("title.y")));
        drawTextCentered("moveMessage", Integer.parseInt(ShadowDungeon.getGameProps().getProperty("prompt.fontSize")), Double.parseDouble(ShadowDungeon.getGameProps().getProperty("moveMessage.y")));

        // choose character prompt

        drawTextCentered("selectMessage", Integer.parseInt(ShadowDungeon.getGameProps().getProperty("prompt.fontSize")), Double.parseDouble(ShadowDungeon.getGameProps().getProperty("selectMessage.y")));

        // character skills

        int fontSize = Integer.parseInt(ShadowDungeon.getGameProps().getProperty("prompt.fontSize"));

        String robotDescription = ShadowDungeon.getMessageProps().getProperty("robotDescription");
        Point robotDescriptionPosition = IOUtils.parseCoords(ShadowDungeon.getGameProps().getProperty("robotMessage"));
        

        String marineDescription = ShadowDungeon.getMessageProps().getProperty("marineDescription");
        Point marineDescriptionPosition = IOUtils.parseCoords(ShadowDungeon.getGameProps().getProperty("marineMessage"));
        
        drawData(robotDescription, fontSize, robotDescriptionPosition);
        drawData(marineDescription, fontSize, marineDescriptionPosition);

        // character sprite
        Point robotSpritePosition = IOUtils.parseCoords(ShadowDungeon.getGameProps().getProperty("Robot"));
        Point marineSpritePosition = IOUtils.parseCoords(ShadowDungeon.getGameProps().getProperty("Marine"));
        ROBOT_SPRITE.draw(robotSpritePosition.x, robotSpritePosition.y);
        MARINE_SPRITE.draw(marineSpritePosition.x, marineSpritePosition.y);


    }

    /**
     * Draws the end screen message indicating whether the player won or lost
     * @param win true if player won, false if player lost
     */
    public static void drawEndMessage(boolean win) {
        drawTextCentered(win ? "gameEnd.won" : "gameEnd.lost", Integer.parseInt(ShadowDungeon.getGameProps().getProperty("title.fontSize")), Double.parseDouble(ShadowDungeon.getGameProps().getProperty("title.y")));
    }

    /**
     * Draws text centered horizontally on the screen at the specified vertical position
     * @param textPath The path to the text in the message properties file
     * @param fontSize The font size for the text
     * @param posY The vertical position to draw the text
     */
    public static void drawTextCentered(String textPath, int fontSize, double posY) {
        Font font = new Font("res/wheaton.otf", fontSize);
        String text = ShadowDungeon.getMessageProps().getProperty(textPath);
        double posX = (Window.getWidth() - font.getWidth(text)) / 2;
        font.drawString(text, posX, posY);
    }

    /**
     * Draws text data at the specified location on the screen
     * @param data The text data to draw
     * @param fontSize The font size for the text
     * @param location The position to draw the text
     */
    public static void drawData(String data, int fontSize, Point location) {
        Font font = new Font("res/wheaton.otf", fontSize);
        font.drawString(data, location.x, location.y);
    }
}
