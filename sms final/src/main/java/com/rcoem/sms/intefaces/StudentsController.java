package com.rcoem.sms.intefaces;

import com.rcoem.sms.application.dto.StudentDetails;
import com.rcoem.sms.application.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentsController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<Void> addStudent(@RequestBody StudentDetails studentDetails) {
        StudentDetails inserted = studentService.createStudent(studentDetails);
        return ResponseEntity.created(URI.create("/students/" + inserted.getId())).build();
    }

    @GetMapping
    public List<StudentDetails> getStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDetails> getStudentById(@PathVariable String id) {
        StudentDetails sd = studentService.getStudentById(id);
        if (sd == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(sd);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDetails> updateStudent(@PathVariable String id, @RequestBody StudentDetails studentDetails) {
        studentDetails.setId(id); // ensure ID from path is used
        StudentDetails updated = studentService.updateStudentById(studentDetails);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable String id) {
        StudentDetails sd = studentService.getStudentById(id);
        if (sd == null) return ResponseEntity.notFound().build();
        studentService.deleteStudentById(sd);
        return ResponseEntity.noContent().build();
    }

    /**
     * Add points to a student (teacher action).
     * Example: PUT /students/{id}/points?points=10  -> adds 10 points to the student
     *
     * You can call with negative points to subtract.
     */
    @PutMapping("/{id}/points")
    public ResponseEntity<StudentDetails> addPoints(@PathVariable String id, @RequestParam int points) {
        try {
            StudentDetails updated = studentService.addPointsToStudent(id, points);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
