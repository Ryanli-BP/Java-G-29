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
import uk.ac.ucl.comp0010.group29.model.Student;
import uk.ac.ucl.comp0010.group29.repository.ModuleRepository;
import uk.ac.ucl.comp0010.group29.repository.StudentRepository;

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
  void addGradeTest() throws Exception {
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
    assertEquals(module.getId(), grade.getModule().getId());
    assertEquals(module.getCode(), grade.getModule().getCode());
    assertEquals(module.getName(), grade.getModule().getName());
    assertEquals(module.isMandatoryNonCondonable(), grade.getModule().isMandatoryNonCondonable());


    assertNotNull(grade.getId());
  }
}
