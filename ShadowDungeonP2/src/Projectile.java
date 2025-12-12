import bagel.Window;
import bagel.util.Point;
import bagel.util.Rectangle;
import bagel.util.Vector2;

/**
 * Abstract base class for all projectiles (bullets and fireballs)
 */
public abstract class Projectile extends GameObject {

    protected double speed;
    protected Vector2 direction;
    protected int damage;
    private boolean offScreen;

    /**
     * Constructs a projectile traveling from position toward target
     * @param position The starting position
     * @param target The target position to aim at
     */
    public Projectile(Point position, Point target) {
        super(position);
        direction = target.asVector().sub(position.asVector()).normalised();
        offScreen = false;
    }

    /**
     * Updates projectile position and checks if it has left the screen
     */
    public void update() {
        position = position.asVector().add(direction).asPoint();

        // Check if projectile's bounding box touches or exceeds window boundary
        Rectangle box = image.getBoundingBoxAt(position);
        Point topLeft = box.topLeft();
        Point bottomRight = box.bottomRight();

        if (topLeft.x <= 0 || bottomRight.x >= Window.getWidth() ||
            topLeft.y <= 0 || bottomRight.y >= Window.getHeight()) {
            offScreen = true;
        }
    }

    /**
     * Checks if projectile has left the screen
     * @return true if off screen, false otherwise
     */
    public boolean isOffScreen() {
        return offScreen;
    }

    /**
     * Marks this projectile as off screen for removal
     */
    public void setOffScreen() {
        offScreen = true;
    }

    /**
     * Gets the damage this projectile deals on impact
     * @return The damage value
     */
    public int getDamage() {
        return damage;
    }
}
