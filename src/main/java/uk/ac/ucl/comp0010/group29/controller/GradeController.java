package uk.ac.ucl.comp0010.group29.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uk.ac.ucl.comp0010.group29.model.Grade;
import uk.ac.ucl.comp0010.group29.model.Student;
import uk.ac.ucl.comp0010.group29.repository.GradeRepository;
import uk.ac.ucl.comp0010.group29.repository.StudentRepository;

import java.util.Map;

@RestController
public class GradeController {
  private final StudentRepository studentRepository;
  private final GradeRepository gradeRepository;

  @Autowired
  public GradeController(StudentRepository studentRepository, GradeRepository gradeRepository) {
    this.studentRepository = studentRepository;
    this.gradeRepository = gradeRepository;
  }

  @PostMapping(value = "/grades/addGrade")
  public ResponseEntity<Grade> addGrade(@RequestBody Grade grade) {
    Student student = studentRepository.findById(grade.getStudent().getId()).orElseThrow();
    grade.setStudent(student);

    gradeRepository.save(grade);

    return ResponseEntity.ok(grade);
  }
}
