package pl.put.poznan.buildinginfo.logic;

/**
 * Base class representing a location in the building hierarchy.
 */
public abstract class Location {

    private int id;
    private String name;

    /** Creates an empty location. */
    public Location() {
    }

    /**
     * Creates a location with an id and optional name.
     * @param id location id
     * @param name optional location name
     */
    public Location(int id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Returns the location id.
     * @return location id
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the location id.
     * @param id location id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Returns the location name.
     * @return location name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the location name.
     * @param name location name
     */
    public void setName(String name) {
        this.name = name;
    }
}
