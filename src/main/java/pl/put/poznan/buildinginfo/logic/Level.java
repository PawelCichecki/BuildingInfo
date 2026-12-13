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
}
