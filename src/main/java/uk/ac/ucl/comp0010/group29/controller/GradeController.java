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

@RestController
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

  @PostMapping(value = "/grades/addGrade")
  public ResponseEntity<Grade> addGrade(@RequestBody Grade grade) {
    Student student = studentRepository.findById(grade.getStudent().getId()).orElseThrow();
    grade.setStudent(student);

    Module module = moduleRepository.findByCode(grade.getModule().getCode()).orElseThrow();
    grade.setModule(module);

    gradeRepository.save(grade);

    return ResponseEntity.ok(grade);
  }
}
