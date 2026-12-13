package pl.put.poznan.buildinginfo.logic;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BuildingHierarchyTest {

    @Test
    void shouldBuildTreeWithOneBuildingThreeLevelsAndExpectedRoomCounts() {
        Building building = new Building(1, "Main Building");

        Level level1 = new Level(10, "Floor 1");
        level1.addLocation(new Room(101, "Room 101", 20.0f, 60.0f, 1.5f, 200.0f));
        level1.addLocation(new Room(102, "Room 102", 25.0f, 75.0f, 2.0f, 250.0f));
        level1.addLocation(new Room(103, "Room 103", 15.0f, 45.0f, 1.2f, 150.0f));

        Level level2 = new Level(20, "Floor 2");
        level2.addLocation(new Room(201, "Room 201", 30.0f, 90.0f, 2.5f, 300.0f));
        level2.addLocation(new Room(202, "Room 202", 35.0f, 105.0f, 3.0f, 350.0f));

        Level level3 = new Level(30, "Floor 3");
        level3.addLocation(new Room(301, "Room 301", 12.0f, 36.0f, 1.0f, 120.0f));
        level3.addLocation(new Room(302, "Room 302", 18.0f, 54.0f, 1.4f, 180.0f));
        level3.addLocation(new Room(303, "Room 303", 22.0f, 66.0f, 1.8f, 220.0f));
        level3.addLocation(new Room(304, "Room 304", 28.0f, 84.0f, 2.2f, 280.0f));

        building.addLocation(level1);
        building.addLocation(level2);
        building.addLocation(level3);

        assertTrue(building instanceof CompositeLocation);
        List<Location> levels = building.getLocations();
        assertEquals(3, levels.size());

        int[] expectedRoomCounts = {3, 2, 4};
        int totalRooms = 0;

        for (int i = 0; i < levels.size(); i++) {
            assertTrue(levels.get(i) instanceof Level);
            assertTrue(levels.get(i) instanceof CompositeLocation);
            Level level = (Level) levels.get(i);
            List<Location> rooms = level.getLocations();
            assertEquals(expectedRoomCounts[i], rooms.size());
            for (Location location : rooms) {
                assertTrue(location instanceof Room);
            }
            totalRooms += rooms.size();
        }

        assertEquals(9, totalRooms);
    }

    @Test
    void shouldPreserveLocationAndRoomProperties() {
        Room room = new Room(101, null, 24.5f, 73.5f, 3.2f, 400.0f);

        assertEquals(101, room.getId());
        assertNull(room.getName());
        assertEquals(24.5f, room.getArea());
        assertEquals(73.5f, room.getCube());
        assertEquals(3.2f, room.getHeating());
        assertEquals(400.0f, room.getLight());

        room.setName("Lecture Hall");
        assertEquals("Lecture Hall", room.getName());
    }

    @Test
    void shouldManageChildrenAndRejectNullLocations() {
        Room room1 = new Room(101, "Office", 10.0f, 30.0f, 1.0f, 100.0f);
        Room room2 = new Room(102, "Lab", 20.0f, 60.0f, 2.0f, 200.0f);
        Level level = new Level(1, null, Arrays.asList(room1, room2));

        assertEquals(2, level.getLocations().size());
        assertTrue(level.removeLocation(room1));
        assertEquals(1, level.getLocations().size());

        level.setLocations(null);
        assertTrue(level.getLocations().isEmpty());

        assertThrows(NullPointerException.class, () -> level.addLocation(null));
        assertThrows(NullPointerException.class, () -> level.setLocations(Arrays.asList(room1, null)));

        Building building = new Building(1, null);
        assertThrows(NullPointerException.class, () -> building.addLocation(null));
    }

    @Test
    void shouldCalculateAreaForRoom() {
        Room room = new Room(101, "Lecture Hall", 24.5f, 73.5f, 3.2f, 400.0f);
        assertEquals(24.5f, room.calculateArea());

        room.setArea(30.25f);
        assertEquals(30.25f, room.calculateArea());

        Room emptyRoom = new Room();
        assertEquals(0.0f, emptyRoom.calculateArea());
    }

    @Test
    void shouldCalculateAreaForLevel() {
        Level level = new Level(10, "Floor 1");
        assertEquals(0.0f, level.calculateArea());

        level.addLocation(new Room(101, "Room 101", 20.5f, 60.0f, 1.5f, 200.0f));
        level.addLocation(new Room(102, "Room 102", 25.25f, 75.0f, 2.0f, 250.0f));
        level.addLocation(new Room(103, "Room 103", 15.0f, 45.0f, 1.2f, 150.0f));

        assertEquals(60.75f, level.calculateArea(), 1e-5f);
    }

    @Test
    void shouldCalculateAreaForBuilding() {
        Building building = new Building(1, "Main Building");
        assertEquals(0.0f, building.calculateArea());

        Level level1 = new Level(10, "Floor 1");
        level1.addLocation(new Room(101, "Room 101", 20.5f, 60.0f, 1.5f, 200.0f));
        level1.addLocation(new Room(102, "Room 102", 25.25f, 75.0f, 2.0f, 250.0f));

        Level emptyLevel = new Level(20, "Floor 2");

        Level level3 = new Level(30, "Floor 3");
        level3.addLocation(new Room(301, "Room 301", 30.0f, 90.0f, 2.5f, 300.0f));

        building.addLocation(level1);
        building.addLocation(emptyLevel);
        building.addLocation(level3);

        Location asLocation = building;
        assertEquals(75.75f, building.calculateArea(), 1e-5f);
        assertEquals(75.75f, asLocation.calculateArea(), 1e-5f);
    }

    @Test
    void shouldCalculateCubeForRoom() {
        Room room = new Room(101, "Lecture Hall", 24.5f, 73.5f, 3.2f, 400.0f);
        assertEquals(73.5f, room.calculateCube());

        room.setCube(80.25f);
        assertEquals(80.25f, room.calculateCube());

        Room emptyRoom = new Room();
        assertEquals(0.0f, emptyRoom.calculateCube());
    }

    @Test
    void shouldCalculateCubeForLevel() {
        Level level = new Level(10, "Floor 1");
        assertEquals(0.0f, level.calculateCube());

        level.addLocation(new Room(101, "Room 101", 20.0f, 60.5f, 1.5f, 200.0f));
        level.addLocation(new Room(102, "Room 102", 25.0f, 75.25f, 2.0f, 250.0f));
        level.addLocation(new Room(103, "Room 103", 15.0f, 45.0f, 1.2f, 150.0f));

        assertEquals(180.75f, level.calculateCube(), 1e-5f);
    }

    @Test
    void shouldCalculateCubeForBuilding() {
        Building building = new Building(1, "Main Building");
        assertEquals(0.0f, building.calculateCube());

        Level level1 = new Level(10, "Floor 1");
        level1.addLocation(new Room(101, "Room 101", 20.0f, 60.5f, 1.5f, 200.0f));
        level1.addLocation(new Room(102, "Room 102", 25.0f, 75.25f, 2.0f, 250.0f));

        Level emptyLevel = new Level(20, "Floor 2");

        Level level3 = new Level(30, "Floor 3");
        level3.addLocation(new Room(301, "Room 301", 30.0f, 90.0f, 2.5f, 300.0f));

        building.addLocation(level1);
        building.addLocation(emptyLevel);
        building.addLocation(level3);

        Location asLocation = building;
        assertEquals(225.75f, building.calculateCube(), 1e-5f);
        assertEquals(225.75f, asLocation.calculateCube(), 1e-5f);
    }

    @Test
    void shouldCalculateLightForRoom() {
        Room room = new Room(101, "Lecture Hall", 25.0f, 75.0f, 3.2f, 400.0f);
        assertEquals(16.0f, room.calculateLight(), 1e-5f);

        Room zeroAreaRoom = new Room(102, "Closet", 0.0f, 10.0f, 0.5f, 100.0f);
        assertEquals(0.0f, zeroAreaRoom.calculateLight());

        Room emptyRoom = new Room();
        assertEquals(0.0f, emptyRoom.calculateLight());
    }

    @Test
    void shouldCalculateLightForLevel() {
        Level level = new Level(10, "Floor 1");
        assertEquals(0.0f, level.calculateLight());

        level.addLocation(new Room(101, "Room 101", 10.0f, 30.0f, 1.0f, 100.0f));
        level.addLocation(new Room(102, "Room 102", 30.0f, 90.0f, 2.0f, 600.0f));

        assertEquals(17.5f, level.calculateLight(), 1e-5f);
    }

    @Test
    void shouldCalculateLightForBuilding() {
        Building building = new Building(1, "Main Building");
        assertEquals(0.0f, building.calculateLight());

        Level level1 = new Level(10, "Floor 1");
        level1.addLocation(new Room(101, "Room 101", 10.0f, 30.0f, 1.0f, 100.0f));
        level1.addLocation(new Room(102, "Room 102", 20.0f, 60.0f, 1.5f, 300.0f));

        Level level2 = new Level(20, "Floor 2");
        level2.addLocation(new Room(201, "Room 201", 20.0f, 60.0f, 2.0f, 400.0f));

        building.addLocation(level1);
        building.addLocation(level2);

        Location asLocation = building;
        assertEquals(16.0f, building.calculateLight(), 1e-5f);
        assertEquals(16.0f, asLocation.calculateLight(), 1e-5f);

        building.addLocation(new Level(30, "Empty Floor"));
        assertEquals(16.0f, building.calculateLight(), 1e-5f);
    }
}
