package acsse.csc2a.nova.file;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.StringTokenizer;

import acsse.csc2a.nova.models.*;

public class CelestialBodyFileReader {
    public static SolarSystem readSolarSystemFile(File solarFile) {
        SolarSystem solar = null;
        try (Scanner solarIn = new Scanner(solarFile)) {
            int maxBodies = countLines(solarFile);
            String solarName = solarFile.getName().split("\\.")[0];
            solar = new SolarSystem(solarName, maxBodies);

            while (solarIn.hasNextLine()) {
                String line = solarIn.nextLine();
                processLine(line, solar);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return solar;
    }

    private static void processLine(String line, SolarSystem solar) {
        if (Star.validate(line)) {
            parseAndAddStar(line, solar);
        } else if (Planet.validate(line)) {
            parseAndAddPlanet(line, solar);
        } else if (Comet.validate(line)) {
            parseAndAddComet(line, solar);
        } else if (Moon.validate(line)) {
            parseAndAddMoon(line, solar);
        } else {
            System.out.println("Invalid entry: " + line);
        }
    }

    private static void parseAndAddStar(String line, SolarSystem solar) {
        StringTokenizer tokens = new StringTokenizer(line, "\t");
        if (tokens.countTokens() != 5) return;

        String name = tokens.nextToken();
        String colour = tokens.nextToken();
        int radius = Integer.parseInt(tokens.nextToken());
        int age = Integer.parseInt(tokens.nextToken());
        String parentName = tokens.nextToken();

        CelestialBody parent = parentName.equals("null") ? null : solar.getBodyFromName(parentName);
        solar.addBody(new Star(name, radius, EColour.valueOf(colour), parent, age));
    }

    private static void parseAndAddPlanet(String line, SolarSystem solar) {
        StringTokenizer tokens = new StringTokenizer(line, "\t");
        if (tokens.countTokens() != 5) return;

        String name = tokens.nextToken();
        String colour = tokens.nextToken();
        int radius = Integer.parseInt(tokens.nextToken());
        float habitable = Float.parseFloat(tokens.nextToken());
        String parentName = tokens.nextToken();

        CelestialBody parent = parentName.equals("null") ? null : solar.getBodyFromName(parentName);
        solar.addBody(new Planet(name, radius, EColour.valueOf(colour), parent, habitable));
    }

    private static void parseAndAddComet(String line, SolarSystem solar) {
        StringTokenizer tokens = new StringTokenizer(line, "\t");
        if (tokens.countTokens() != 5) return;

        String name = tokens.nextToken();
        String colour = tokens.nextToken();
        int radius = Integer.parseInt(tokens.nextToken());
        String radiation = tokens.nextToken();
        String parentName = tokens.nextToken();

        CelestialBody parent = parentName.equals("null") ? null : solar.getBodyFromName(parentName);
        solar.addBody(new Comet(name, radius, EColour.valueOf(colour), parent, radiation));
    }

    private static void parseAndAddMoon(String line, SolarSystem solar) {
        StringTokenizer tokens = new StringTokenizer(line, "\t");
        if (tokens.countTokens() != 5) return;

        String name = tokens.nextToken();
        String colour = tokens.nextToken();
        int radius = Integer.parseInt(tokens.nextToken());
        Moon.MoonMetal metal = Moon.MoonMetal.valueOf(tokens.nextToken());
        String parentName = tokens.nextToken();

        CelestialBody parent = parentName.equals("null") ? null : solar.getBodyFromName(parentName);
        solar.addBody(new Moon(name, radius, EColour.valueOf(colour), parent, metal));
    }

    private static int countLines(File file) {
        int count = 0;
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                scanner.nextLine();
                count++;
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return count;
    }
}