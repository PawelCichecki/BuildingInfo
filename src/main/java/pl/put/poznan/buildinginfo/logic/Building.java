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
}
