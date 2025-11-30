package com.rcoem.sms.intefaces;

import com.rcoem.sms.application.dto.CourseDetails;
import com.rcoem.sms.application.services.CourseService;
import com.rcoem.sms.config.auth.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping
    public ResponseEntity<?> createCourse(@RequestBody CourseDetails course,
                                          Authentication authentication) {
        // Get teacher ID from authenticated user instead of request body
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        String teacherId = userPrincipal.getId();

        System.out.println("Creating course with teacher ID: " + teacherId);
        course.setCreatedBy(teacherId);

        CourseDetails saved = courseService.createCourse(course);
        return ResponseEntity.created(URI.create("/courses/" + saved.getId())).body(saved);
    }

    @GetMapping
    public List<CourseDetails> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDetails> getById(@PathVariable String id) {
        CourseDetails cd = courseService.getCourseById(id);
        if (cd == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(cd);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseDetails> updateCourse(@PathVariable String id, @RequestBody CourseDetails course) {
        course.setId(id);
        CourseDetails updated = courseService.updateCourseById(course);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable String id) {
        courseService.deleteCourseById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Enroll a student in a course:
     * POST /courses/{id}/enroll?studentId={studentId}
     */
    @PostMapping("/{id}/enroll")
    public ResponseEntity<?> enrollStudent(@PathVariable("id") String courseId,
                                           @RequestParam("studentId") String studentId) {
        courseService.enrollStudent(courseId, studentId);
        return ResponseEntity.ok().build();
    }

    /**
     * Un-enroll a student:
     * DELETE /courses/{id}/enroll?studentId={studentId}
     */
    @DeleteMapping("/{id}/enroll")
    public ResponseEntity<?> unenrollStudent(@PathVariable("id") String courseId,
                                             @RequestParam("studentId") String studentId) {
        courseService.unenrollStudent(courseId, studentId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get courses for a student.
     * GET /courses/student/{studentId}
     */
    @GetMapping("/student/{studentId}")
    public List<CourseDetails> getCoursesForStudent(@PathVariable String studentId) {
        return courseService.getCoursesForStudent(studentId);
    }

    /**
     * Get student ids enrolled in a course.
     * GET /courses/{id}/students
     */
    @GetMapping("/{id}/students")
    public List<String> getStudentsForCourse(@PathVariable("id") String courseId) {
        return courseService.getStudentsForCourse(courseId);
    }
}