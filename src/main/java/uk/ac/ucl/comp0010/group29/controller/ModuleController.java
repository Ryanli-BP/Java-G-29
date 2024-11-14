package uk.ac.ucl.comp0010.group29.controller;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.ucl.comp0010.group29.model.Module;
import uk.ac.ucl.comp0010.group29.repository.ModuleRepository;

/**
 * Controller for module objects.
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
   * Add module response entity.
   *
   * @param params the params
   * @return the response entity
   */
  @PostMapping(value = "/modules/addModule")
  public ResponseEntity<Module> addModule(@RequestBody Map<String, String> params) {
    Module module = new Module();
    module.setCode(params.get("code"));
    module.setName(params.get("name"));
    module.setMandatoryNonCondonable(Boolean.parseBoolean(params.get("mnc")));
    module = moduleRepository.save(module);
    return ResponseEntity.ok(module);
  }

  /**
   * Gets module.
   *
   * @param id the id
   * @return the module
   */
  @GetMapping(value = "/modules/{id}")
  public ResponseEntity<Module> getModule(@PathVariable Long id) {
    Module module = moduleRepository.findById(id).orElse(null);
    if (module == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(module);
  }
}
