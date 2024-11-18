package uk.ac.ucl.comp0010.group29.model;

import org.junit.jupiter.api.Test;
import uk.ac.ucl.comp0010.group29.model.Module;
import static org.junit.jupiter.api.Assertions.*;

public class ModuleTest {

  @Test
  void testSettersAndGetters() {
    Module module = new Module();
    module.setCode("CS102");
    module.setName("Data Structures");
    module.setMandatoryNonCondonable(false);
    module.setId(1L);

    assertEquals("CS102", module.getCode());
    assertEquals("Data Structures", module.getName());
    assertEquals(1L, module.getId());
    assertFalse(module.isMandatoryNonCondonable());
  }

  @Test
  void testConstructor() {
    Module module = new Module("COMP0010", "Software Engineering", true);
    assertEquals("COMP0010", module.getCode());
    assertEquals("Software Engineering", module.getName());
    assertTrue(module.isMandatoryNonCondonable());
  }
}
