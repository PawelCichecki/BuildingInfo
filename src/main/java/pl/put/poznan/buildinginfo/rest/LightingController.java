package pl.put.poznan.buildinginfo.rest;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import pl.put.poznan.buildinginfo.logic.Level;
import pl.put.poznan.buildinginfo.logic.Location;
import pl.put.poznan.buildinginfo.logic.Room;

@RestController
public class LightingController {

    @PostMapping(value = "/light", produces = "application/json")
    public MetricResponse getLightingPower(@RequestBody Location location) {
        if (location instanceof Room) {
            return new MetricResponse(location, "light", ((Room) location).getLight());
        }
        if (location instanceof Level) {
            try {
                return new MetricResponse(location, "light", ((Level) location).calculateLight());
            } catch (IllegalArgumentException ex) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage(), ex);
            }
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Expected a room or level");
    }
}
