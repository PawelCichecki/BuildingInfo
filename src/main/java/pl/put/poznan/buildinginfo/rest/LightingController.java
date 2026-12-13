package pl.put.poznan.buildinginfo.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import pl.put.poznan.buildinginfo.logic.Room;

/** REST controller exposing lighting power calculations. */
@RestController
public class LightingController {

    /** Logger for lighting endpoint requests. */
    private static final Logger logger = LoggerFactory.getLogger(LightingController.class);

    /**
     * Returns the lighting power for the submitted room.
     * @param room target room
     * @return metric response containing lighting power
     */
    @PostMapping(value = "/light", produces = "application/json")
    public MetricResponse getLightingPower(@RequestBody Room room) {
        float light = room.getLight();
        logger.info("Calculated light for Room id={}", room.getId());
        logger.debug("Room id={}, metric=light, value={}", room.getId(), light);
        return new MetricResponse(room, "light", light);
    }
}
