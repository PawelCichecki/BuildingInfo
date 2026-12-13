package pl.put.poznan.buildinginfo.rest;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import pl.put.poznan.buildinginfo.logic.Building;
import pl.put.poznan.buildinginfo.logic.Level;
import pl.put.poznan.buildinginfo.logic.Location;
import pl.put.poznan.buildinginfo.logic.Room;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LocationJsonTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void deserializesBuildingHierarchy() throws Exception {
        String json = "{"
                + "\"type\":\"building\","
                + "\"id\":1,"
                + "\"name\":\"Main Building\","
                + "\"locations\":["
                + "  {"
                + "    \"type\":\"level\","
                + "    \"id\":10,"
                + "    \"name\":\"Floor 1\","
                + "    \"locations\":["
                + "      {\"type\":\"room\",\"id\":101,\"name\":\"Room 101\",\"area\":20.5,\"cube\":61.5,\"heating\":1.5,\"light\":200.0},"
                + "      {\"type\":\"room\",\"id\":102,\"area\":15.0,\"cube\":45.0,\"heating\":1.2,\"light\":150.0}"
                + "    ]"
                + "  }"
                + "]"
                + "}";

        Location result = objectMapper.readValue(json, Location.class);

        assertTrue(result instanceof Building);
        Building building = (Building) result;
        assertEquals(1, building.getId());
        assertEquals("Main Building", building.getName());
        assertEquals(1, building.getLocations().size());

        Level level = (Level) building.getLocations().get(0);
        assertEquals(10, level.getId());
        assertEquals("Floor 1", level.getName());
        assertEquals(2, level.getLocations().size());

        Room room1 = (Room) level.getLocations().get(0);
        assertEquals(101, room1.getId());
        assertEquals("Room 101", room1.getName());
        assertEquals(20.5f, room1.getArea());
        assertEquals(61.5f, room1.getCube());
        assertEquals(1.5f, room1.getHeating());
        assertEquals(200.0f, room1.getLight());

        Room room2 = (Room) level.getLocations().get(1);
        assertEquals(102, room2.getId());
        assertNull(room2.getName());
        assertEquals(15.0f, room2.getArea());
    }

    @Test
    void serializesTypeAndOmitsNullNames() throws Exception {
        Building building = new Building(1, null);
        Level level = new Level(10, "Floor 1");
        level.addLocation(new Room(101, null, 20.0f, 60.0f, 1.5f, 200.0f));
        building.addLocation(level);

        String json = objectMapper.writeValueAsString(building);
        JsonNode root = objectMapper.readTree(json);

        assertEquals("building", root.get("type").asText());
        assertEquals(1, root.get("id").asInt());
        assertFalse(root.has("name"));

        JsonNode levelNode = root.get("locations").get(0);
        assertEquals("level", levelNode.get("type").asText());
        assertEquals("Floor 1", levelNode.get("name").asText());

        JsonNode roomNode = levelNode.get("locations").get(0);
        assertEquals("room", roomNode.get("type").asText());
        assertEquals(101, roomNode.get("id").asInt());
        assertFalse(roomNode.has("name"));
        assertEquals(20.0, roomNode.get("area").asDouble(), 1e-5);
    }

    @Test
    void roundTripsBuildingHierarchy() throws Exception {
        Building original = new Building(1, "Campus");
        Level level = new Level(10, "Ground");
        level.addLocation(new Room(101, "Hall", 50.0f, 150.0f, 3.0f, 500.0f));
        level.addLocation(new Room(102, null, 12.5f, 37.5f, 1.1f, 125.0f));
        original.addLocation(level);

        String json = objectMapper.writeValueAsString(original);
        Building restored = (Building) objectMapper.readValue(json, Location.class);

        assertEquals(original.getId(), restored.getId());
        assertEquals(original.getName(), restored.getName());
        assertEquals(1, restored.getLocations().size());

        Level restoredLevel = (Level) restored.getLocations().get(0);
        assertEquals(10, restoredLevel.getId());
        assertEquals("Ground", restoredLevel.getName());
        assertEquals(2, restoredLevel.getLocations().size());

        Room r1 = (Room) restoredLevel.getLocations().get(0);
        Room r2 = (Room) restoredLevel.getLocations().get(1);
        assertEquals("Hall", r1.getName());
        assertEquals(50.0f, r1.getArea());
        assertNull(r2.getName());
        assertEquals(12.5f, r2.getArea());
        assertEquals(1.1f, r2.getHeating());
    }

    @Test
    void serializesMetricResponse() throws Exception {
        Room named = new Room(101, "Office", 25.0f, 75.0f, 1.5f, 250.0f);
        Room unnamed = new Room(102, null, 15.5f, 46.5f, 1.0f, 155.0f);

        JsonNode namedNode = objectMapper.readTree(
                objectMapper.writeValueAsString(new MetricResponse(named, "area", 25.0f))
        );
        assertEquals(101, namedNode.get("id").asInt());
        assertEquals("Office", namedNode.get("name").asText());
        assertEquals("area", namedNode.get("metric").asText());
        assertEquals(25.0, namedNode.get("value").asDouble(), 1e-5);

        JsonNode unnamedNode = objectMapper.readTree(
                objectMapper.writeValueAsString(new MetricResponse(unnamed, "area", 15.5f))
        );
        assertEquals(102, unnamedNode.get("id").asInt());
        assertFalse(unnamedNode.has("name"));
        assertEquals("area", unnamedNode.get("metric").asText());
        assertEquals(15.5, unnamedNode.get("value").asDouble(), 1e-5);
    }
}
