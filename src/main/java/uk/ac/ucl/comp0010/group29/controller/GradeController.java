package uk.ac.ucl.comp0010.group29.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.ucl.comp0010.group29.model.Grade;
import uk.ac.ucl.comp0010.group29.model.Module;
import uk.ac.ucl.comp0010.group29.model.Student;
import uk.ac.ucl.comp0010.group29.repository.GradeRepository;
import uk.ac.ucl.comp0010.group29.repository.ModuleRepository;
import uk.ac.ucl.comp0010.group29.repository.StudentRepository;

/**
 * REST controller for managing grades.
 */
@RestController
@RequestMapping("/grades")
public class GradeController {
  private final StudentRepository studentRepository;
  private final ModuleRepository moduleRepository;
  private final GradeRepository gradeRepository;

  /**
   * Instantiates a new Grade controller.
   *
   * @param studentRepository the student repository
   * @param moduleRepository  the module repository
   * @param gradeRepository   the grade repository
   */
  @Autowired
  public GradeController(StudentRepository studentRepository, ModuleRepository moduleRepository,
      GradeRepository gradeRepository) {
    this.studentRepository = studentRepository;
    this.moduleRepository = moduleRepository;
    this.gradeRepository = gradeRepository;
  }

  /**
   * Adds a new grade.
   *
   * @param params a map containing the student ID, module code, and score
   * @return the created Grade object
   */
  @PostMapping("/addGrade")
  public ResponseEntity<Grade> addGrade(@RequestBody Map<String, String> params) {
    Student student =
        studentRepository.findById(Long.valueOf(params.get("student_id"))).orElseThrow();
    Module module =
        moduleRepository.findByCode(String.valueOf(params.get("module_code"))).orElseThrow();
    int score = Integer.parseInt(params.get("score"));

    Grade grade = new Grade();
    grade.setStudent(student);
    grade.setModule(module);
    grade.setScore(score);

    grade = gradeRepository.save(grade);

    return ResponseEntity.ok(grade);
  }
}
