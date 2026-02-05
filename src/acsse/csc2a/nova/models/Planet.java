package acsse.csc2a.nova.models;

/**
 * Represents a Planet, a type of celestial body with a habitability index.
 */
public class Planet extends CelestialBody {
    private float habitable;

    public Planet(String name, int radius, EColour colour, CelestialBody parent, float habitable) {
        super(name, radius, colour, parent);
        this.habitable = habitable;
    }

    public static boolean validate(String line) {
        String regex = "^\\[\\w+\\]\\t(RED|GREEN|BLUE|CYAN|MAGENTA|YELLOW)\\t\\d+\\t\\d+\\.\\d+\\t(\\w+|null)$";
        return line.matches(regex);
    }

    @Override
    public String toString() {
        return String.format("[PLANET] %s | Radius: %,dkm | Orbiting: %s | Habitability: %.2f%%",
                getName(), getRadius(), (getParent() == null ? "None" : getParent().getName()), habitable * 100);
    }

    // Getters and setters
    public float getHabitable() { return habitable; }
    public void setHabitable(float habitable) { this.habitable = habitable; }
}