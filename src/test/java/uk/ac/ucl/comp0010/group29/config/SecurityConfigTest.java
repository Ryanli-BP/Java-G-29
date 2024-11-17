package uk.ac.ucl.comp0010.group29.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
public class SecurityConfigTest {
  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private SecurityFilterChain filterChain;

  @Test
  void testSecurityFilterChain() {
    assertNotNull(filterChain);
  }

  @Test
  void testGetRequest() throws Exception {
    MvcResult action =
        mockMvc.perform(MockMvcRequestBuilders.get("/").header("Origin", "*")).andReturn();
    assertEquals(HttpStatus.OK.value(), action.getResponse().getStatus());
    assertEquals("*", action.getResponse().getHeader("Access-Control-Allow-Origin"));
  }
}

