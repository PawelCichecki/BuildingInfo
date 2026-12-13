package pl.put.poznan.buildinginfo.logic;

import java.util.List;

/**
 * Represents a building level composed of rooms.
 */
public class Level extends CompositeLocation {

    /** Creates an empty level. */
    public Level() {
        super();
    }

    /**
     * Creates a level with an id and optional name.
     * @param id level id
     * @param name optional level name
     */
    public Level(int id, String name) {
        super(id, name);
    }

    /**
     * Creates a level with initial child locations.
     * @param id level id
     * @param name optional level name
     * @param locations initial child locations
     */
    public Level(int id, String name, List<Location> locations) {
        super(id, name, locations);
    }

    /**
     * Calculates total lighting power divided by total room area.
     * @return lighting power per square metre, or zero for a level with no area
     */
    public float calculateLight() {
        double totalPower = 0;
        double totalArea = 0;
        for (Location location : getLocations()) {
            if (!(location instanceof Room)) {
                throw new IllegalArgumentException("A level can only contain rooms");
            }
            Room room = (Room) location;
            totalPower += room.getLight();
            totalArea += room.getArea();
        }
        return totalArea == 0 ? 0f : (float) (totalPower / totalArea);
    }
}
