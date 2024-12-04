package uk.ac.ucl.comp0010.group29.controller;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.ucl.comp0010.group29.model.Module;
import uk.ac.ucl.comp0010.group29.repository.ModuleRepository;

/**
 * REST controller for module objects.
 */
@RestController
public class ModuleController {
  private final ModuleRepository moduleRepository;

  /**
   * Instantiates a new Module controller.
   *
   * @param moduleRepository the module repository
   */
  public ModuleController(ModuleRepository moduleRepository) {
    this.moduleRepository = moduleRepository;
  }

  /**
   * Adds a new module.
   *
   * @param params the map containing the module code, name, and mnc status
   * @return the module object created or an error message if setting from params fails
   */
  @PostMapping(value = "/modules/addModule")
  public ResponseEntity<Module> addModule(@RequestBody Map<String, String> params) {
    Module module = new Module();
    module.setCode(params.get("code"));
    module.setName(params.get("name"));
    module.setMnc(Boolean.parseBoolean(params.get("mnc")));
    module = moduleRepository.save(module);
    return ResponseEntity.ok(module);
  }
}
