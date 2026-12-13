package pl.put.poznan.buildinginfo.logic;

/**
 * Represents a single room with its physical parameters.
 */
public class Room extends Location {

    private float area;
    private float cube;
    private float heating;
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
    public float calculateArea() { return area; }

    /**
     * Calculates the volume of the room in m^3.
     * @return room volume in m^3
     */
    @Override
    public float calculateCube() {
        return cube;
    }
}
