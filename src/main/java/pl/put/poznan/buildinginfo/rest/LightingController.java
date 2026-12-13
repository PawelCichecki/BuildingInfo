package pl.put.poznan.buildinginfo.rest;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import pl.put.poznan.buildinginfo.logic.Room;

@RestController
public class LightingController {

    @PostMapping(value = "/light", produces = "application/json")
    public MetricResponse getLightingPower(@RequestBody Room room) {
        return new MetricResponse(room, "light", room.getLight());
    }
}
