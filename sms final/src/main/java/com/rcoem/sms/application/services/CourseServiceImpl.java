package com.rcoem.sms.application.services;

import com.rcoem.sms.application.dto.CourseDetails;
import com.rcoem.sms.application.mapper.CourseMapper;
import com.rcoem.sms.domain.entities.CourseEnrollment;
import com.rcoem.sms.domain.entities.CourseInfo;
import com.rcoem.sms.domain.entities.StudentInfo;
import com.rcoem.sms.domain.repositories.CourseEnrollmentRepository;
import com.rcoem.sms.domain.repositories.CourseRepository;
import com.rcoem.sms.domain.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private CourseEnrollmentRepository enrollmentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseMapper courseMapper;

    @Override
    public CourseDetails createCourse(CourseDetails courseDetails) {
        // ADD DEBUGGING
        System.out.println("=== CREATE COURSE DEBUG ===");
        System.out.println("Input CourseDetails: " + courseDetails);

        if (courseDetails.getId() == null || courseDetails.getId().isBlank()) {
            courseDetails.setId("COURSE" + UUID.randomUUID());
        }

        CourseInfo entity = courseMapper.toEntity(courseDetails);
        System.out.println("CourseInfo Entity before save: " + entity);

        CourseInfo saved = courseRepository.save(entity);
        System.out.println("CourseInfo Entity after save: " + saved);

        CourseDetails result = courseMapper.toDto(saved);
        System.out.println("Final CourseDetails DTO: " + result);
        System.out.println("=== END DEBUG ===");

        return result;
    }

    @Override
    public List<CourseDetails> getAllCourses() {
        return courseRepository.findAll().stream().map(courseMapper::toDto).toList();
    }

    @Override
    public CourseDetails getCourseById(String id) {
        return courseRepository.findById(id).map(courseMapper::toDto).orElse(null);
    }

    @Override
    public CourseDetails updateCourseById(CourseDetails courseDetails) {
        if (courseDetails == null || courseDetails.getId() == null) {
            throw new RuntimeException("invalid course data");
        }
        CourseInfo existing = courseRepository.findById(courseDetails.getId())
                .orElseThrow(() -> new RuntimeException("course not found"));

        if (courseDetails.getTitle() != null) existing.setTitle(courseDetails.getTitle());
        if (courseDetails.getDescription() != null) existing.setDescription(courseDetails.getDescription());
        if (courseDetails.getCapacity() != null) existing.setCapacity(courseDetails.getCapacity());
        if (courseDetails.getStartDate() != null) existing.setStartDate(courseDetails.getStartDate());
        if (courseDetails.getEndDate() != null) existing.setEndDate(courseDetails.getEndDate());
        if (courseDetails.getCreatedBy() != null) existing.setCreatedBy(courseDetails.getCreatedBy());

        CourseInfo saved = courseRepository.save(existing);
        return courseMapper.toDto(saved);
    }

    @Override
    public void deleteCourseById(String id) {
        // Cascade: remove enrollments first (safer)
        enrollmentRepository.findByCourseId(id).forEach(enrollmentRepository::delete);
        courseRepository.deleteById(id);
    }

    @Override
    public void enrollStudent(String courseId, String studentId) {
        CourseInfo course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("course not found"));
        StudentInfo student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("student not found"));

        // check capacity
        Integer capacity = course.getCapacity();
        if (capacity != null && capacity > 0) {
            long enrolledCount = enrollmentRepository.countByCourseId(courseId);
            if (enrolledCount >= capacity) {
                throw new RuntimeException("course is full");
            }
        }

        // prevent duplicate enrollment
        if (enrollmentRepository.findByCourseIdAndStudentId(courseId, studentId).isPresent()) {
            throw new RuntimeException("student already enrolled");
        }

        CourseEnrollment enrollment = CourseEnrollment.of(studentId, courseId);
        enrollmentRepository.save(enrollment);
    }

    @Override
    public void unenrollStudent(String courseId, String studentId) {
        CourseEnrollment enrollment = enrollmentRepository.findByCourseIdAndStudentId(courseId, studentId)
                .orElseThrow(() -> new RuntimeException("enrollment not found"));
        enrollmentRepository.delete(enrollment);
    }

    @Override
    public List<CourseDetails> getCoursesForStudent(String studentId) {
        List<CourseEnrollment> enrollments = enrollmentRepository.findByStudentId(studentId);
        List<String> courseIds = enrollments.stream().map(CourseEnrollment::getCourseId).collect(Collectors.toList());
        return courseRepository.findAllById(courseIds).stream().map(courseMapper::toDto).toList();
    }

    @Override
    public List<String> getStudentsForCourse(String courseId) {
        return enrollmentRepository.findByCourseId(courseId).stream()
                .map(CourseEnrollment::getStudentId)
                .collect(Collectors.toList());
    }
}