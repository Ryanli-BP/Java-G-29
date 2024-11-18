package uk.ac.ucl.comp0010.group29.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import uk.ac.ucl.comp0010.group29.model.Module;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
public class ModuleControllerTest {
  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Test
  void addModuleTest() throws Exception {
    Map<String, String> params = new HashMap<String, String>();
    params.put("code", "COMP0011");
    params.put("name", "Software Engineering");
    params.put("mnc", "true");

    MvcResult action = mockMvc.perform(MockMvcRequestBuilders.post("/modules/addModule")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(params)))
        .andReturn();
    assertEquals(HttpStatus.OK.value(), action.getResponse().getStatus());

    Module module = objectMapper.readValue(action.getResponse().getContentAsString(), Module.class);
    assertEquals("COMP0011", module.getCode());
    assertEquals("Software Engineering", module.getName());
    assertTrue(module.isMandatoryNonCondonable());
    assertNotNull(module.getId());
  }
}
