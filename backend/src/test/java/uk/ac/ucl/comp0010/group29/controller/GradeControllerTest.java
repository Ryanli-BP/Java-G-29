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
import uk.ac.ucl.comp0010.group29.model.Grade;
import uk.ac.ucl.comp0010.group29.model.Module;
import uk.ac.ucl.comp0010.group29.model.Registration;
import uk.ac.ucl.comp0010.group29.model.Student;
import uk.ac.ucl.comp0010.group29.repository.ModuleRepository;
import uk.ac.ucl.comp0010.group29.repository.StudentRepository;
import uk.ac.ucl.comp0010.group29.repository.RegistrationRepository;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
public class GradeControllerTest {
  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Autowired
  private StudentRepository studentRepository;

  @Autowired
  private ModuleRepository moduleRepository;

  @Autowired
  private RegistrationRepository registrationRepository;

  Student student;
  Module module;
  Registration registration;

  @BeforeEach
  void beforeEach() {
    student = new Student();
    student.setId(1L);
    student.setFirstName("WingHo");
    student.setLastName("Yeung");
    student.setUsername("winghoyeung");
    student.setEmail("wingho@gmail.com");
    student = studentRepository.save(student);

    module = new Module();
    module.setCode("COMP0010");
    module.setName("Software Engineering");
    module.setMnc(true);
    module = moduleRepository.save(module);
  }

  @Test
  void addGradeTest() throws Exception {
    registration = new Registration();
    registration.setStudent(student);
    registration.setModule(module);
    registration = registrationRepository.save(registration);

    Map<String, String> params = new HashMap<>();
    params.put("student_id", String.valueOf(student.getId()));
    params.put("module_code", module.getCode());
    params.put("score", "85");

    MvcResult action = mockMvc.perform(MockMvcRequestBuilders
            .post("/grades/addGrade")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(params)))
        .andReturn();
    assertEquals(HttpStatus.OK.value(), action.getResponse().getStatus());

    Grade grade = objectMapper.readValue(action.getResponse().getContentAsString(), Grade.class);
    assertEquals(module.getCode(), grade.getModule().getCode());
    assertEquals(module.getName(), grade.getModule().getName());
    assertEquals(module.getMnc(), grade.getModule().getMnc());

    assertNotNull(grade.getId());
  }

  @Test
  void addGradeNoRegistrationTest() throws Exception {
    module = new Module();
    module.setCode("COMP0001");
    module.setName("Engineering");
    module.setMnc(false);
    module = moduleRepository.save(module);

    Map<String, String> params = new HashMap<>();
    params.put("student_id", String.valueOf(student.getId()));
    params.put("module_code", module.getCode());
    params.put("score", "70");

    MvcResult action = mockMvc.perform(MockMvcRequestBuilders
            .post("/grades/addGrade")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(params)))
        .andReturn();
    assertEquals(HttpStatus.BAD_REQUEST.value(), action.getResponse().getStatus());
  }
}
