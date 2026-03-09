package com.student.controller;

import com.student.dto.StudentDTO;
import com.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
   private final StudentService service;
    public StudentController(StudentService service) {
     this.service = service;
    }
    @GetMapping("/{id}")
        public ResponseEntity<StudentDTO>getStudent1(@PathVariable Long id){
        return ResponseEntity.ok(service.getStudentById(id));
        }

    @PostMapping
    public ResponseEntity<StudentDTO>createStudent1(@RequestBody StudentDTO dto){
    return ResponseEntity.ok(service.createStudent(dto));
        }

    @GetMapping
    public ResponseEntity<List<StudentDTO>>getAllStudents(){
        return ResponseEntity.ok(service.getAllStudents());
    }
}
