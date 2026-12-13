package pl.put.poznan.buildinginfo.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Represents a single room with its physical parameters.
 */
public class Room extends Location {

    /** Logger for room calculations. */
    private static final Logger logger = LoggerFactory.getLogger(Room.class);

    /** Room area in m^2. */
    private float area;

    /** Room volume in m^3. */
    private float cube;

    /** Heating energy level. */
    private float heating;

    /** Total lighting power. */
    private float light;

    /** Creates an empty room. */
    public Room() {
        super();
    }

    /**
     * Creates a room with all parameters.
     * @param id room id
     * @param name optional room name
     * @param area area in m^2
     * @param cube volume in m^3
     * @param heating heating energy level
     * @param light total lighting power
     */
    public Room(int id, String name, float area, float cube, float heating, float light) {
        super(id, name);
        this.area = area;
        this.cube = cube;
        this.heating = heating;
        this.light = light;
    }

    /**
     * Returns the room area in m^2.
     * @return room area
     */
    public float getArea() {
        return area;
    }

    /**
     * Sets the room area in m^2.
     * @param area room area
     */
    public void setArea(float area) {
        this.area = area;
    }

    /**
     * Returns the room volume in m^3.
     * @return room volume
     */
    public float getCube() {
        return cube;
    }

    /**
     * Sets the room volume in m^3.
     * @param cube room volume
     */
    public void setCube(float cube) {
        this.cube = cube;
    }

    /**
     * Returns the heating energy level.
     * @return heating level
     */
    public float getHeating() {
        return heating;
    }

    /**
     * Sets the heating energy level.
     * @param heating heating level
     */
    public void setHeating(float heating) {
        this.heating = heating;
    }

    /**
     * Returns the total lighting power.
     * @return lighting power
     */
    public float getLight() {
        return light;
    }

    /**
     * Sets the total lighting power.
     * @param light lighting power
     */
    public void setLight(float light) {
        this.light = light;
    }

    /**
     * Calculates the area of this room in square meters.
     * @return room area in m^2
     */
    @Override
    public float calculateArea() {
        logger.debug("Room id={} area={}", getId(), area);
        return area;
    }

    /**
     * Calculates the volume of the room in m^3.
     * @return room volume in m^3
     */
    @Override
    public float calculateCube() {
        logger.debug("Room id={} cube={}", getId(), cube);
        return cube;
    }

    /**
     * Calculates the total lighting power of the room.
     * @return room lighting power
     */
    @Override
    public float calculateTotalLight() {
        logger.debug("Room id={} light={}", getId(), light);
        return light;
    }
}
