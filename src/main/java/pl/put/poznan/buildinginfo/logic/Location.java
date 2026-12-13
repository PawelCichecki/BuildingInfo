package pl.put.poznan.buildinginfo.logic;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Base class representing a location in the building hierarchy.
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Building.class, name = "building"),
        @JsonSubTypes.Type(value = Level.class, name = "level"),
        @JsonSubTypes.Type(value = Room.class, name = "room")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
public abstract class Location {

    /** Unique location identifier. */
    private int id;

    /** Optional location name. */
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

    /**
     * Calculates total area of the location in square meters.
     * @return total area in m^2
     */
    public abstract float calculateArea();

    /**
     * Calculates the total volume of this location in m^3.
     * @return total volume in m^3
     */
    public abstract float calculateCube();

    /**
     * Calculates the total lighting power of this location.
     * @return total lighting power
     */
    public abstract float calculateTotalLight();

    /**
     * Calculates lighting power per square meter of this location.
     * @return lighting power per square meter, or zero when area is non-positive
     */
    public float calculateLight() {
        float totalArea = calculateArea();
        if (totalArea <= 0.0f) {
            return 0.0f;
        }
        return calculateTotalLight() / totalArea;
    }
}
