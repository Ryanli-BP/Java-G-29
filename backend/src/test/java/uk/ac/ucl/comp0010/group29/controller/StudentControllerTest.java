package uk.ac.ucl.comp0010.group29.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import uk.ac.ucl.comp0010.group29.model.Student;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
public class StudentControllerTest {
  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Test
  void addStudentTest() throws Exception {
    Map<String, String> params = new HashMap<String, String>();
    params.put("student_id", "3");
    params.put("firstName", "WingHo");
    params.put("lastName", "Yeung");
    params.put("username", "winghoyeung");
    params.put("email", "winghoyeung@gmail.com");

    MvcResult action = mockMvc.perform(
        MockMvcRequestBuilders.post("/students/addStudent").contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(params))).andReturn();
    assertEquals(HttpStatus.OK.value(), action.getResponse().getStatus());

    Student student =
        objectMapper.readValue(action.getResponse().getContentAsString(), Student.class);
    assertEquals("WingHo", student.getFirstName());
    assertEquals("Yeung", student.getLastName());
    assertEquals("winghoyeung", student.getUsername());
    assertEquals("winghoyeung@gmail.com", student.getEmail());
    assertEquals(3, student.getId());
  }

  @Test
  void getStudentByIdTest() throws Exception {
    MvcResult action =
        mockMvc.perform(MockMvcRequestBuilders.get("/search-students").param("id", "3"))
            .andReturn();
    assertEquals(HttpStatus.OK.value(), action.getResponse().getStatus());

    Student student =
        objectMapper.readValue(action.getResponse().getContentAsString(), Student.class);
    assertEquals("WingHo", student.getFirstName());
    assertEquals("Yeung", student.getLastName());
    assertEquals("winghoyeung", student.getUsername());
    assertEquals("winghoyeung@gmail.com", student.getEmail());
    assertEquals(3, student.getId());
  }

  @Test
  void getStudentByIdNotFoundTest() throws Exception {
    MvcResult action =
        mockMvc.perform(MockMvcRequestBuilders.get("/search-students").param("id", "4"))
            .andReturn();
    assertEquals(HttpStatus.NOT_FOUND.value(), action.getResponse().getStatus());
  }
}
