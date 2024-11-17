package uk.ac.ucl.comp0010.group29.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uk.ac.ucl.comp0010.group29.model.Grade;
import uk.ac.ucl.comp0010.group29.model.Module;
import uk.ac.ucl.comp0010.group29.model.Student;
import uk.ac.ucl.comp0010.group29.repository.GradeRepository;
import uk.ac.ucl.comp0010.group29.repository.ModuleRepository;
import uk.ac.ucl.comp0010.group29.repository.StudentRepository;

import java.util.Map;

/**
 * REST controller for managing grades.
 */
@RestController
@RequestMapping("/grades")
public class GradeController {
  private final StudentRepository studentRepository;
  private final ModuleRepository moduleRepository;
  private final GradeRepository gradeRepository;

  @Autowired
  public GradeController(StudentRepository studentRepository, ModuleRepository moduleRepository, GradeRepository gradeRepository) {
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
    Long studentId = Long.parseLong(params.get("studentId"));
    String moduleCode = params.get("moduleCode");
    int score = Integer.parseInt(params.get("score"));

    Student student = studentRepository.findById(studentId).orElseThrow();
    Module module = moduleRepository.findByCode(moduleCode).orElseThrow();

    Grade grade = new Grade();
    grade.setStudent(student);
    grade.setModule(module);
    grade.setScore(score);

    grade = gradeRepository.save(grade);

    return ResponseEntity.ok(grade);
  }
}
