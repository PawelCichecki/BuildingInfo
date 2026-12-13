package pl.put.poznan.buildinginfo.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import pl.put.poznan.buildinginfo.logic.Location;

/** REST controller exposing lighting power calculations. */
@RestController
public class LightingController {

    /** Logger for lighting endpoint requests. */
    private static final Logger logger = LoggerFactory.getLogger(LightingController.class);

    /**
     * Returns lighting power per square meter for the submitted location.
     * @param location target room, level or building
     * @return lighting metric in power per square meter
     */
    @PostMapping(value = "/light", produces = "application/json")
    public MetricResponse getLightingPower(@RequestBody Location location) {
        float light = location.calculateLight();
        logger.info("Calculated light for {} id={}", location.getClass().getSimpleName(), location.getId());
        logger.debug("Location id={}, metric=light, value={}", location.getId(), light);
        return new MetricResponse(location, "light", light);
    }
}
