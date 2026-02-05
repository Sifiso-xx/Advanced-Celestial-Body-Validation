package acsse.csc2a.nova.models;

/**
 * Represents a Moon, a type of celestial body with a metal composition.
 */
public class Moon extends CelestialBody {
    public enum MoonMetal { IRON, NICKEL, LEAD; }
    private MoonMetal metal;

    public Moon(String name, int radius, EColour colour, CelestialBody parent, MoonMetal metal) {
        super(name, radius, colour, parent);
        this.metal = metal;
    }

    public static boolean validate(String line) {
        String regex = "^\\[\\w+\\]\\t(RED|GREEN|BLUE|CYAN|MAGENTA|YELLOW)\\t\\d+\\t(IRON|NICKEL|LEAD)\\t(\\w+|null)$";
        return line.matches(regex);
    }

    @Override
    public String toString() {
        return String.format("[MOON] %s | Radius: %,dkm | Orbiting: %s | Metal: %s",
                getName(), getRadius(), (getParent() == null ? "None" : getParent().getName()), metal);
    }

    // Getters and setters
    public MoonMetal getMetal() { return metal; }
    public void setMetal(MoonMetal metal) { this.metal = metal; }
}