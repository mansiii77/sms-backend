package com.rcoem.sms.application.services;

import com.rcoem.sms.application.dto.CourseDetails;

import java.util.List;

public interface CourseService {
    CourseDetails createCourse(CourseDetails courseDetails);
    List<CourseDetails> getAllCourses();
    CourseDetails getCourseById(String id);
    CourseDetails updateCourseById(CourseDetails courseDetails);
    void deleteCourseById(String id);

    /**
     * Enroll a student in a course (returns updated CourseDetails or throws RuntimeException).
     */
    void enrollStudent(String courseId, String studentId);

    /**
     * Un-enroll a student
     */
    void unenrollStudent(String courseId, String studentId);

    /**
     * List courses for a student
     */
    List<CourseDetails> getCoursesForStudent(String studentId);

    /**
     * List student ids enrolled in a course (simple list of ids)
     */
    List<String> getStudentsForCourse(String courseId);
}
