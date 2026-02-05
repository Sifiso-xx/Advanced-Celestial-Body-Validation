package acsse.csc2a.nova.models;

/**
 * Represents a Star, a type of celestial body with an age attribute.
 */
public class Star extends CelestialBody {
    private int age;

    public Star(String name, int radius, EColour colour, CelestialBody parent, int age) {
        super(name, radius, colour, parent);
        this.age = age;
    }

    public static boolean validate(String line) {
        String regex = "^\\[\\w+\\]\\t(RED|GREEN|BLUE|CYAN|MAGENTA|YELLOW)\\t\\d+\\t\\d+\\t(\\w+|null)$";
        return line.matches(regex);
    }

    @Override
    public String toString() {
        return String.format("[STAR] %s | Radius: %,dkm | Orbiting: %s | Age: %,d million yrs",
                getName(), getRadius(), (getParent() == null ? "None" : getParent().getName()), age);
    }

    // Getters and setters
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}