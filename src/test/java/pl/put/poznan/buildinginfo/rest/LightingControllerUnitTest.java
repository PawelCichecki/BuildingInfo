package pl.put.poznan.buildinginfo.rest;

import org.junit.jupiter.api.Test;
import pl.put.poznan.buildinginfo.logic.Building;
import pl.put.poznan.buildinginfo.logic.Level;
import pl.put.poznan.buildinginfo.logic.Room;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LightingControllerUnitTest {

    @Test
    void returnsRoomDetailsAndLightingPerSquareMeter() {
        Room room = new Room(101, "Office", 25.0f, 75.0f, 1.5f, 250.5f);

        MetricResponse response = new LightingController().getLightingPower(room);

        assertEquals(101, response.getId());
        assertEquals("Office", response.getName());
        assertEquals("light", response.getMetric());
        assertEquals(10.02f, response.getValue(), 1e-5f);
    }

    @Test
    void dividesTotalLightingPowerByTotalLevelArea() {
        Level level = new Level(10, "Floor 1");
        level.addLocation(new Room(101, null, 10, 30, 0, 100));
        level.addLocation(new Room(102, null, 30, 90, 0, 600));

        MetricResponse response = new LightingController().getLightingPower(level);

        assertEquals(10, response.getId());
        assertEquals("Floor 1", response.getName());
        assertEquals("light", response.getMetric());
        assertEquals(17.5f, response.getValue(), 1e-5f);
    }

    @Test
    void returnsZeroWhenLevelHasNoArea() {
        Level level = new Level(10, null);
        assertEquals(0f, level.calculateLight());

        level.addLocation(new Room(101, null, 0, 0, 0, 100));
        assertEquals(0f, level.calculateLight());
    }

    @Test
    void dividesTotalLightingPowerByTotalBuildingArea() {
        Building building = new Building(1, "Office");
        Level ground = new Level(10, null);
        ground.addLocation(new Room(101, null, 10, 30, 0, 100));
        Level upper = new Level(20, null);
        upper.addLocation(new Room(201, null, 30, 90, 0, 600));
        building.addLocation(ground);
        building.addLocation(upper);

        MetricResponse response = new LightingController().getLightingPower(building);

        assertEquals(1, response.getId());
        assertEquals("Office", response.getName());
        assertEquals("light", response.getMetric());
        assertEquals(17.5f, response.getValue(), 1e-5f);
    }

    @Test
    void returnsZeroForEmptyBuilding() {
        assertEquals(0f, new Building().calculateLight());
    }
}
