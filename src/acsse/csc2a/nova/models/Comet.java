package acsse.csc2a.nova.models;

/**
 * Represents a Comet, a type of celestial body with a radiation attribute.
 */
public class Comet extends CelestialBody {
    private String radiation;

    public Comet(String name, int radius, EColour colour, CelestialBody parent, String radiation) {
        super(name, radius, colour, parent);
        this.radiation = radiation;
    }

    public static boolean validate(String line) {
        String regex = "^\\[\\w+\\]\\t(RED|GREEN|BLUE|CYAN|MAGENTA|YELLOW)\\t\\d+\\t[a-z]+\\t(\\w+|null)$";
        return line.matches(regex);
    }

    @Override
    public String toString() {
        return String.format("[COMET] %s | Radius: %,dkm | Orbiting: %s | Radiation: %s",
                getName(), getRadius(), (getParent() == null ? "None" : getParent().getName()), radiation);
    }

    // Getters and setters
    public String getRadiation() { return radiation; }
    public void setRadiation(String radiation) { this.radiation = radiation; }
}