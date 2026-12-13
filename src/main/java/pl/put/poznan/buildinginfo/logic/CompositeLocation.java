package pl.put.poznan.buildinginfo.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Abstract location that holds child locations.
 */
public abstract class CompositeLocation extends Location {

    /** Logger for composite location operations. */
    private static final Logger logger = LoggerFactory.getLogger(CompositeLocation.class);

    /** Child locations contained in this composite location. */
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
        Location nonNullLocation = Objects.requireNonNull(location, "Location cannot be null");
        locations.add(nonNullLocation);
        logger.debug("Added {} id={} to {} id={}",
                nonNullLocation.getClass().getSimpleName(), nonNullLocation.getId(),
                getClass().getSimpleName(), getId());
    }

    /**
     * Removes a child location.
     * @param location child location to remove
     * @return true if removed
     */
    public boolean removeLocation(Location location) {
        boolean removed = locations.remove(location);
        logger.debug("Removed location from {} id={}: {}", getClass().getSimpleName(), getId(), removed);
        return removed;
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
        logger.info("Calculated area for {} id={}: {}", getClass().getSimpleName(), getId(), totalArea);
        logger.debug("{} id={} area summed from {} child locations",
                getClass().getSimpleName(), getId(), locations.size());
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
        logger.info("Calculated cube for {} id={}: {}", getClass().getSimpleName(), getId(), totalCube);
        logger.debug("{} id={} cube summed from {} child locations",
                getClass().getSimpleName(), getId(), locations.size());
        return totalCube;
    }

    /**
     * Calculates the total lighting power of all child locations.
     * @return sum of child locations' lighting power
     */
    @Override
    public float calculateTotalLight() {
        float totalLight = 0.0f;
        for (Location location : locations) {
            totalLight += location.calculateTotalLight();
        }
        logger.info("Calculated total light for {} id={}: {}", getClass().getSimpleName(), getId(), totalLight);
        logger.debug("{} id={} total light summed from {} child locations",
                getClass().getSimpleName(), getId(), locations.size());
        return totalLight;
    }

    /**
     * Replaces internal child list with validated non-null entries.
     * @param locations new child locations
     */
    private void replaceLocations(List<Location> locations) {
        this.locations = new ArrayList<>();
        if (locations != null) {
            for (Location location : locations) {
                this.locations.add(Objects.requireNonNull(location, "Location cannot be null"));
            }
        }
    }
}
