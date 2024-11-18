package uk.ac.ucl.comp0010.group29.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import uk.ac.ucl.comp0010.group29.model.Grade;
import uk.ac.ucl.comp0010.group29.model.Module;
import uk.ac.ucl.comp0010.group29.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
public class RestConfigurationTest {

  @Autowired
  private RepositoryRestConfiguration repositoryRestConfiguration;

  @Test
  public void testExposeIdsForEntities() {
    assertTrue(repositoryRestConfiguration.isIdExposedFor(Student.class));
    assertTrue(repositoryRestConfiguration.isIdExposedFor(Module.class));
    assertTrue(repositoryRestConfiguration.isIdExposedFor(Grade.class));
  }
}
