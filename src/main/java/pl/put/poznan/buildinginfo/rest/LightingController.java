package pl.put.poznan.buildinginfo.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import pl.put.poznan.buildinginfo.logic.Building;
import pl.put.poznan.buildinginfo.logic.Level;
import pl.put.poznan.buildinginfo.logic.Location;
import pl.put.poznan.buildinginfo.logic.Room;

/** REST controller exposing lighting power calculations. */
@RestController
public class LightingController {

    /** Logger for lighting endpoint requests. */
    private static final Logger logger = LoggerFactory.getLogger(LightingController.class);

    /**
     * Returns total lighting power for a room, power per square metre for a level,
     * or the mean of the level results for a building.
     * @param location target room, level or building
     * @return lighting metric for the submitted location
     * @throws ResponseStatusException if the location hierarchy is invalid
     */
    @PostMapping(value = "/light", produces = "application/json")
    public MetricResponse getLightingPower(@RequestBody Location location) {
        float light;
        try {
            if (location instanceof Room) {
                light = ((Room) location).getLight();
            } else if (location instanceof Level) {
                light = ((Level) location).calculateLight();
            } else if (location instanceof Building) {
                light = ((Building) location).calculateLight();
            } else {
                throw new IllegalArgumentException("Expected a room, level or building");
            }
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage(), ex);
        }
        logger.info("Calculated light for {} id={}", location.getClass().getSimpleName(), location.getId());
        logger.debug("Location id={}, metric=light, value={}", location.getId(), light);
        return new MetricResponse(location, "light", light);
    }
}
