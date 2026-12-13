package pl.put.poznan.buildinginfo.rest;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import pl.put.poznan.buildinginfo.app.BuildingInfoApplication;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.http.MediaType.TEXT_PLAIN;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = BuildingInfoApplication.class)
@AutoConfigureMockMvc
class BuildingInfoControllerTest {

    private static final String ROOM =
            "{\"type\":\"room\",\"id\":101,\"area\":24.5,\"cube\":73.5,\"light\":245}";
    private static final String LEVEL =
            "{\"type\":\"level\",\"id\":10,\"locations\":[" + ROOM
                    + ",{\"type\":\"room\",\"id\":102,\"area\":15.5,\"cube\":45,\"light\":555}]}";
    private static final String BUILDING =
            "{\"type\":\"building\",\"id\":1,\"name\":\"Office\",\"locations\":["
                    + LEVEL + ",{\"type\":\"level\",\"id\":20,\"locations\":["
                    + "{\"type\":\"room\",\"id\":201,\"area\":10,\"cube\":60,\"light\":100}]}]}";

    @Autowired
    private MockMvc mvc;

    @Test
    void returnsRoomAreaWithoutOptionalName() throws Exception {
        mvc.perform(post("/area").contentType(APPLICATION_JSON).content(ROOM))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(APPLICATION_JSON))
                .andExpect(content().json("{\"id\":101,\"metric\":\"area\",\"value\":24.5}", true));
    }

    @Test
    void returnsTotalAreaForLevel() throws Exception {
        mvc.perform(post("/area").contentType(APPLICATION_JSON).content(LEVEL))
                .andExpect(status().isOk())
                .andExpect(content().json("{\"id\":10,\"metric\":\"area\",\"value\":40}", true));
    }

    @Test
    void returnsBuildingNameAndAreaAcrossLevels() throws Exception {
        mvc.perform(post("/area").contentType(APPLICATION_JSON).content(BUILDING))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(APPLICATION_JSON))
                .andExpect(content().json("{\"id\":1,\"name\":\"Office\",\"metric\":\"area\",\"value\":50}", true));
    }

    @ParameterizedTest
    @ValueSource(strings = {"level", "building"})
    void acceptsEmptyCompositeForArea(String type) throws Exception {
        String input = "{\"type\":\"" + type + "\",\"id\":1,\"locations\":[]}";
        mvc.perform(post("/area").contentType(APPLICATION_JSON).content(input))
                .andExpect(status().isOk())
                .andExpect(content().json("{\"id\":1,\"metric\":\"area\",\"value\":0}", true));
    }

    @Test
    void returnsRoomVolume() throws Exception {
        mvc.perform(post("/cube").contentType(APPLICATION_JSON).content(ROOM))
                .andExpect(status().isOk())
                .andExpect(content().json("{\"id\":101,\"metric\":\"cube\",\"value\":73.5}", true));
    }

    @Test
    void returnsTotalVolumeForLevel() throws Exception {
        mvc.perform(post("/cube").contentType(APPLICATION_JSON).content(LEVEL))
                .andExpect(status().isOk())
                .andExpect(content().json("{\"id\":10,\"metric\":\"cube\",\"value\":118.5}", true));
    }

    @Test
    void returnsBuildingNameAndVolumeAcrossLevels() throws Exception {
        mvc.perform(post("/cube").contentType(APPLICATION_JSON).content(BUILDING))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(APPLICATION_JSON))
                .andExpect(content().json("{\"id\":1,\"name\":\"Office\",\"metric\":\"cube\",\"value\":178.5}", true));
    }

    @Test
    void returnsRoomLighting() throws Exception {
        mvc.perform(post("/light").contentType(APPLICATION_JSON).content(ROOM))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(APPLICATION_JSON))
                .andExpect(content().json("{\"id\":101,\"metric\":\"light\",\"value\":10}", true));
    }

    @Test
    void returnsLevelLighting() throws Exception {
        mvc.perform(post("/light").contentType(APPLICATION_JSON).content(LEVEL))
                .andExpect(status().isOk())
                .andExpect(content().json("{\"id\":10,\"metric\":\"light\",\"value\":20}", true));
    }

    @Test
    void returnsBuildingLighting() throws Exception {
        mvc.perform(post("/light").contentType(APPLICATION_JSON).content(BUILDING))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(APPLICATION_JSON))
                .andExpect(content().json("{\"id\":1,\"name\":\"Office\",\"metric\":\"light\",\"value\":18}", true));
    }

    @ParameterizedTest
    @ValueSource(strings = {"{}", "{\"type\":\"unknown\"}", "[]", "{", ""})
    void rejectsInvalidLocationJson(String input) throws Exception {
        mvc.perform(post("/area").contentType(APPLICATION_JSON).content(input))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectsNonJsonContent() throws Exception {
        mvc.perform(post("/cube").contentType(TEXT_PLAIN).content(ROOM))
                .andExpect(status().isUnsupportedMediaType());
    }
}
