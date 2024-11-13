package uk.ac.ucl.comp0010.group29.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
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
import uk.ac.ucl.comp0010.group29.model.Module;
import uk.ac.ucl.comp0010.group29.repository.ModuleRepository;
import uk.ac.ucl.comp0010.group29.repository.StudentRepository;
import static org.junit.jupiter.api.Assertions.assertEquals;
import uk.ac.ucl.comp0010.group29.model.Registration;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.HashMap;
import java.util.Map;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
public class RegistrationControllerTest {
  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Autowired
  private StudentRepository studentRepository;

  @Autowired
  private ModuleRepository moduleRepository;

  Student student;
  Module module;

  @BeforeEach
  void beforeEach() {
    student = new Student();
    student.setFirstName("WingHo");
    student.setLastName("Yeung");
    student.setUsername("winghoyeung");
    student.setEmail("wingho@gmail.com");
    student = studentRepository.save(student);

    module = new Module();
    module.setCode("COMP0010");
    module.setName("Software Engineering");
    module.setMandatoryNonCondonable(true);
    module = moduleRepository.save(module);
  }

  @Test
  void addRegistrationTest() throws Exception {
    Map<String, String> params = new HashMap<String, String>();
    params.put("student_id", String.valueOf(1));
    params.put("module_id", "COMP0010");

    MvcResult action = mockMvc.perform(MockMvcRequestBuilders
        .post("/registrations/addRegistration")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(params)))
        .andReturn();
    assertEquals(HttpStatus.OK.value(), action.getResponse().getStatus());

    Registration registration = objectMapper.readValue(action.getResponse().getContentAsString(), Registration.class);
    assertEquals(student.getId(), registration.getStudent().getId());
    assertEquals(student.getFirstName(), registration.getStudent().getFirstName());
    assertEquals(student.getLastName(), registration.getStudent().getLastName());
    assertEquals(student.getUsername(), registration.getStudent().getUsername());
    assertEquals(student.getEmail(), registration.getStudent().getEmail());

    assertEquals(module.getId(), registration.getModule().getId());
    assertEquals(module.getCode(), registration.getModule().getCode());
    assertEquals(module.getName(), registration.getModule().getName());
    assertEquals(module.isMandatoryNonCondonable(), registration.getModule().isMandatoryNonCondonable());

    assertNotNull(registration.getId());
  }
}
