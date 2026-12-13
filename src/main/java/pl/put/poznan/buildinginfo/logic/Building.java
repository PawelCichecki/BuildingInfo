package pl.put.poznan.buildinginfo.logic;

import java.util.List;

/**
 * Represents a building composed of levels.
 */
public class Building extends CompositeLocation {

    /** Creates an empty building. */
    public Building() {
        super();
    }

    /**
     * Creates a building with an id and optional name.
     * @param id building id
     * @param name optional building name
     */
    public Building(int id, String name) {
        super(id, name);
    }

    /**
     * Creates a building with initial child locations.
     * @param id building id
     * @param name optional building name
     * @param locations initial child locations
     */
    public Building(int id, String name, List<Location> locations) {
        super(id, name, locations);
    }

    /**
     * Averages the lighting power per square metre of all levels equally.
     * @return mean lighting power per square metre, or zero for an empty building
     */
    public float calculateLight() {
        List<Location> levels = getLocations();
        if (levels.isEmpty()) {
            return 0f;
        }
        double sum = 0;
        for (Location location : levels) {
            if (!(location instanceof Level)) {
                throw new IllegalArgumentException("A building can only contain levels");
            }
            sum += ((Level) location).calculateLight();
        }
        return (float) (sum / levels.size());
    }
}
