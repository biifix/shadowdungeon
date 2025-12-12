import bagel.*;
import bagel.util.Point;
import bagel.util.Rectangle;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * Player character that can move around and between rooms, defeat enemies, collect coins
 */
public class Player extends GameObject {

    private Point prevPosition;
    private double health;
    private double speed;
    private double coins = 0;
    private int keys = 0;

    private ArrayList<Projectile> projectiles = new ArrayList<>();


    
    private boolean faceLeft = false;
    private Character character = null;

    private static final Image RIGHT_IMAGE = new Image("res/player_right.png");
    private static final Image LEFT_IMAGE = new Image("res/player_left.png");

    /**
     * Constructs a player at the specified position
     * @param position The starting position
     */
    public Player(Point position) {
        super(position);
        this.image = RIGHT_IMAGE;
        this.speed = Double.parseDouble(ShadowDungeon.getGameProps().getProperty("movingSpeed"));
        this.health = Double.parseDouble(ShadowDungeon.getGameProps().getProperty("initialHealth"));
    }

    /**
     * Updates player movement, shooting, and projectiles based on input
     * @param input The input handler for keyboard and mouse
     */
    public void update(Input input) {
        // check movement keys and mouse cursor
        double currX = position.x;
        double currY = position.y;

        if (input.isDown(Keys.A)) {
            currX -= speed;
        }
        if (input.isDown(Keys.D)) {
            currX += speed;
        }
        if (input.isDown(Keys.W)) {
            currY -= speed;
        }
        if (input.isDown(Keys.S)) {
            currY += speed;
        }

        faceLeft = input.getMouseX() < currX;

        // shoot
        if (character != null) {
            character.getWeapon().update();

            if (input.isDown(MouseButtons.LEFT) || input.isDown(MouseButtons.RIGHT)) {
                Bullet bullet = character.getWeapon().shoot(position, input.getMousePosition());
                if (bullet != null) {
                    projectiles.add(bullet);
                }
            }
        }

        // update the player position accordingly and ensure it can't move past the game window
        Rectangle rect = image.getBoundingBoxAt(new Point(currX, currY));
        Point topLeft = rect.topLeft();
        Point bottomRight = rect.bottomRight();
        if (topLeft.x >= 0 && bottomRight.x <= Window.getWidth() && topLeft.y >= 0 && bottomRight.y <= Window.getHeight()) {
            move(currX, currY);
        }

        // update projectiles
        Iterator<Projectile> iterator = projectiles.iterator();
        while (iterator.hasNext()) {
            Projectile bullet = iterator.next();
            bullet.update();

            // Remove bullets that go off-screen
            if (bullet.isOffScreen()) {
                iterator.remove();
            }
        }
    }
    
    /**
     * Moves the player to a new position
     * @param x The x coordinate
     * @param y The y coordinate
     */
    public void move(double x, double y) {
        prevPosition = position;
        position = new Point(x, y);
    }

    /**
     * Draws the player and their projectiles on screen
     */
    @Override
    public void draw() {
        // draw projectiles behind player
        for (Projectile bullet : projectiles) {
            if (bullet.isOffScreen() == false) {
                bullet.draw();
            }
        }

        // draw player
        if (character != null) {
            image = character.getImage(faceLeft);
        } else {
            image = faceLeft ? LEFT_IMAGE : RIGHT_IMAGE; // NOTE: this is an example of using the ternary operator
        }
        image.draw(position.x, position.y);
        UserInterface.drawStats(health, coins, keys, character != null ? character.weapon.getWeaponLevel().getLevel() : 0);
    }

    /**
     * Adds coins to the player's total
     * @param coins The number of coins to add
     */
    public void earnCoins(double coins) {
        this.coins += coins;
    }

    /**
     * Applies damage to the player and triggers game over if health reaches zero
     * @param damage The amount of damage to apply
     */
    public void receiveDamage(double damage) {
        health -= damage;
        if (health <= 0) {
            ShadowDungeon.changeToGameOverRoom();
        }
    }

    /**
     * Gets the player's previous position before last move
     * @return The previous position
     */
    public Point getPrevPosition() {
        return prevPosition;
    }

    /**
     * Gets the player's selected character
     * @return The character, or null if none selected
     */
    public Character getCharacter() {
        return character;
    }

    /**
     * Sets the player's character
     * @param character The character to set
     */
    public void setCharacter(Character character) {
        this.character = character;
    }

    /**
     * Gets the player's current coin count
     * @return The number of coins
     */
    public double getCoins() {
        return coins;
    }

    /**
     * Purchases healing if player has enough coins
     * @param cost The coin cost
     * @param healing The amount of health to restore
     */
    public void storeHeal(int cost, int healing) {
        if (coins >= cost) {
            coins -= cost;
            health += healing;
        }
    }

    /**
     * Upgrades the player's weapon if affordable and not already elite
     * @param cost The coin cost for upgrade
     */
    public void upgradeWeapon(int cost) {

        if (character != null) {
            if (coins >= cost && character.getWeapon().getWeaponLevel() != WeaponLevel.ELITE) {
                coins -= cost;
                character.getWeapon().upgradeWeapon();
            }
        }
    }

    /**
     * Gets the list of player's active projectiles
     * @return ArrayList of player projectiles
     */
    public ArrayList<Projectile> getPlayerProjectiles() {
        return projectiles;
    }

    /**
     * Gets the number of keys the player has collected
     * @return The key count
     */
    public int getKeys() {
        return keys;
    }

    /**
     * Adds one key to the player's inventory
     */
    public void collectKey() {
        keys++;
    }

    /**
     * Removes one key from the player's inventory
     */
    public void useKey() {
        keys--;
    }
}
