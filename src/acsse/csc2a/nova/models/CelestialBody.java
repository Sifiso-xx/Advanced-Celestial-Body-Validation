package acsse.csc2a.nova.models;

/**
 * Represents a celestial body within a solar system.
 * <p>
 * Each celestial body has a name, a colour, and a radius. Optionally, it can have a parent celestial body.
 * The name provided may include square brackets, which are removed during construction.
 * </p>
 * 
 * @author Mavundla S
 * @version P04
 */
public abstract class CelestialBody {
    private String name;
    private EColour colour;
    private int radius;
    private CelestialBody parent;

    /**
     * Constructs a {@code CelestialBody} with the specified name, radius, colour, and parent.
     * <p>
     * If the provided name contains square brackets, they are removed before storing.
     * </p>
     *
     * @param name   the name of the celestial body (may include square brackets which are removed)
     * @param radius the radius of the celestial body
     * @param colour the colour of the celestial body
     * @param parent the parent celestial body; may be {@code null} if none exists
     */
    public CelestialBody(String name, int radius, EColour colour, CelestialBody parent) {
        name = name.replace("[", "").replace("]", "");
        this.name = name;
        this.colour = colour;
        this.radius = radius;
        this.parent = parent;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public EColour getColour() { return colour; }
    public void setColour(EColour colour) { this.colour = colour; }
    public int getRadius() { return radius; }
    public void setRadius(int radius) { this.radius = radius; }
    public CelestialBody getParent() { return parent; }
    public void setParent(CelestialBody parent) { this.parent = parent; }
}