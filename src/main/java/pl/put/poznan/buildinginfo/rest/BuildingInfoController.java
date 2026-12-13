package pl.put.poznan.buildinginfo.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.put.poznan.buildinginfo.logic.Location;

/** JSON endpoints for location metrics of a room, level or building. */
@RestController
@RequestMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
public class BuildingInfoController {

    /** Logger for REST controller operations. */
    private static final Logger logger = LoggerFactory.getLogger(BuildingInfoController.class);

    /**
     * Returns the area of the submitted location.
     * @param location room, level or building
     * @return area in square meters
     */
    @PostMapping("/area")
    public MetricResponse getArea(@RequestBody Location location) {
        return response(location, "area", location.calculateArea());
    }

    /**
     * Returns the volume of the submitted location.
     * @param location room, level or building
     * @return volume in cubic meters
     */
    @PostMapping("/cube")
    public MetricResponse getCube(@RequestBody Location location) {
        return response(location, "cube", location.calculateCube());
    }

    /**
     * Returns the lighting power per square meter of the submitted location.
     * @param location room, level or building
     * @return lighting power per square meter
     */
    @PostMapping("/light")
    public MetricResponse getLight(@RequestBody Location location) {
        return response(location, "light", location.calculateLight());
    }

    /**
     * Logs the calculated metric and wraps it into a response object.
     * @param location target location
     * @param metric metric name
     * @param value calculated value
     * @return metric response
     */
    private MetricResponse response(Location location, String metric, float value) {
        logger.info("Calculated {} for {} id={}", metric, location.getClass().getSimpleName(), location.getId());
        logger.debug("Location id={}, metric={}, value={}", location.getId(), metric, value);
        return new MetricResponse(location, metric, value);
    }
}
