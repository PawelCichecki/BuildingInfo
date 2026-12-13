package pl.put.poznan.buildinginfo.logic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Abstract location that holds child locations.
 */
public abstract class CompositeLocation extends Location {

    private List<Location> locations = new ArrayList<>();

    /** Creates an empty composite location. */
    public CompositeLocation() {
        super();
    }

    /**
     * Creates a composite location with an id and optional name.
     * @param id location id
     * @param name optional location name
     */
    public CompositeLocation(int id, String name) {
        super(id, name);
    }

    /**
     * Creates a composite location with initial child locations.
     * @param id location id
     * @param name optional location name
     * @param locations initial child locations
     */
    public CompositeLocation(int id, String name, List<Location> locations) {
        super(id, name);
        replaceLocations(locations);
    }

    /**
     * Adds a child location.
     * @param location child location to add
     */
    public void addLocation(Location location) {
        locations.add(Objects.requireNonNull(location, "Location cannot be null"));
    }

    /**
     * Removes a child location.
     * @param location child location to remove
     * @return true if removed
     */
    public boolean removeLocation(Location location) {
        return locations.remove(location);
    }

    /**
     * Returns an unmodifiable list of child locations.
     * @return child locations
     */
    public List<Location> getLocations() {
        return Collections.unmodifiableList(locations);
    }

    /**
     * Replaces the list of child locations.
     * @param locations new child locations
     */
    public void setLocations(List<Location> locations) {
        replaceLocations(locations);
    }

    /**
     * Calculates total area of all child locations in square meters.
     * @return sum of child locations' areas in m^2
     */
    @Override
    public float calculateArea() {
        float totalArea = 0.0f;
        for (Location location : locations) {
            totalArea += location.calculateArea();
        }
        return totalArea;
    }

    /**
     * Calculates the total volume of all child locations in m^3.
     * @return sum of child locations' volumes in m^3
     */
    @Override
    public float calculateCube() {
        float totalCube = 0.0f;
        for (Location location : locations) {
            totalCube += location.calculateCube();
        }
        return totalCube;
    }

    private void replaceLocations(List<Location> locations) {
        this.locations = new ArrayList<>();
        if (locations != null) {
            for (Location location : locations) {
                this.locations.add(Objects.requireNonNull(location, "Location cannot be null"));
            }
        }
    }
}
