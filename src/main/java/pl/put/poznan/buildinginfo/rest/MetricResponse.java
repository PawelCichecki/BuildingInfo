package pl.put.poznan.buildinginfo.rest;

import com.fasterxml.jackson.annotation.JsonInclude;
import pl.put.poznan.buildinginfo.logic.Location;

import java.util.Objects;

/**
 * Calculated metric response for a location.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MetricResponse {

    /** Location identifier. */
    private int id;

    /** Optional location name. */
    private String name;

    /** Metric name. */
    private String metric;

    /** Calculated metric value. */
    private float value;

    /** Creates an empty response. */
    public MetricResponse() {
    }

    /**
     * Creates a response from explicit values.
     * @param id location id
     * @param name optional location name
     * @param metric metric name
     * @param value calculated value
     */
    public MetricResponse(int id, String name, String metric, float value) {
        this.id = id;
        this.name = name;
        this.metric = metric;
        this.value = value;
    }

    /**
     * Creates a response for a location.
     * @param location target location
     * @param metric metric name
     * @param value calculated value
     */
    public MetricResponse(Location location, String metric, float value) {
        Objects.requireNonNull(location, "Location cannot be null");
        this.id = location.getId();
        this.name = location.getName();
        this.metric = metric;
        this.value = value;
    }

    /**
     * Gets the location id.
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
     * Gets the location name.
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
     * Gets the metric name.
     * @return metric name
     */
    public String getMetric() {
        return metric;
    }

    /**
     * Sets the metric name.
     * @param metric metric name
     */
    public void setMetric(String metric) {
        this.metric = metric;
    }

    /**
     * Gets the metric value.
     * @return metric value
     */
    public float getValue() {
        return value;
    }

    /**
     * Sets the metric value.
     * @param value metric value
     */
    public void setValue(float value) {
        this.value = value;
    }
}
