package com.example.samost;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/members")
public class StudentController {
    private final StudentRep studentRep;

    public StudentController(StudentRep studentRep) {
        this.studentRep = studentRep;
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentRep.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable("id") int id) {
        Optional<Student> memberData = studentRep.findById(id);
        if (memberData.isPresent()) {
            return ResponseEntity.ok(memberData.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentRep.save(student));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable("id") int id, @RequestBody Student student) {
        Optional<Student> memberData = studentRep.findById(id);
        if (memberData.isPresent()) {
            Student _student = memberData.get();
            _student.setFullName(student.getFullName());
            _student.setSchoolClass(student.getSchoolClass());
            _student.setEmail(student.getEmail());
            return ResponseEntity.ok(studentRep.save(_student));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable("id") int id) {
        studentRep.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
