package org.example.springboot.controller;

import jakarta.validation.Valid;
import org.example.springboot.entity.Students;
import org.example.springboot.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService=studentService;
    }

    //create
    @PostMapping("/create")
    public ResponseEntity<Students> createStudent(@Valid @RequestBody Students studentEntity) {
        Students student = studentService.studentReq(studentEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    //Get
    @GetMapping("/get/{id}")
    public ResponseEntity<Students> getStudent(@PathVariable Long id) {
        Students students = studentService.getStudent(id);
        if(students == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(students);
    }

    //GetAll
    @GetMapping("/get/all")
    public ResponseEntity<List<Students>> getAll() {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudents());
    }

    //Update
    @PutMapping("/update/{id}")
    public ResponseEntity<Students> update(@PathVariable Long id, @Valid @RequestBody Students updatedStudent) {
        Students st = studentService.update(id, updatedStudent);
        if(st == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(st);
    }

    //Delete-Hard
    @DeleteMapping("/delete-hard/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        Boolean deleted = studentService.delete(id);
        if(!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body("Student Deleted Permanent");
    }

    //Delete-Soft
    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> softDelete(@PathVariable Long id) {
        Boolean isDeleted = studentService.softDelete(id);
        if(!isDeleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body("Deleted");
    }
}
