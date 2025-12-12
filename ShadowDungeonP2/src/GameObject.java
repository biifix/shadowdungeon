import bagel.Image;
import bagel.util.Point;

/**
 * Abstract base class for all game objects with position and collision detection
 */
public abstract class GameObject {
    protected Point position;
    protected Image image;

    /**
     * Constructs a game object at the specified position
     * @param position The position of the object
     */
    public GameObject(Point position) {
        this.position = position;
    }

    /**
     * Draws the game object at its current position
     */
    public void draw() {
        image.draw(position.x, position.y);
    }

    /**
     * Checks if this object has collided with another game object
     * @param object The other object to check collision with
     * @return true if colliding, false otherwise
     */
    public boolean hasCollidedWith(GameObject object) {
        return image.getBoundingBoxAt(position).intersects(object.image.getBoundingBoxAt(object.position));
    }

    /**
     * Gets the position of this game object
     * @return The position
     */
    public Point getPosition() {
        return position;
    }

    /**
     * Gets the image of this game object
     * @return The image
     */
    public Image getImage() {
        return image;
    }
}
