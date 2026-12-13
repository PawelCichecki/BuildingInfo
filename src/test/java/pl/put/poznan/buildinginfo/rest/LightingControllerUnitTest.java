package pl.put.poznan.buildinginfo.rest;

import org.junit.jupiter.api.Test;
import pl.put.poznan.buildinginfo.logic.Room;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LightingControllerUnitTest {

    @Test
    void returnsRoomDetailsAndTotalLightingPower() {
        Room room = new Room(101, "Office", 25.0f, 75.0f, 1.5f, 250.5f);

        MetricResponse response = new LightingController().getLightingPower(room);

        assertEquals(101, response.getId());
        assertEquals("Office", response.getName());
        assertEquals("light", response.getMetric());
        assertEquals(250.5f, response.getValue());
    }
}
