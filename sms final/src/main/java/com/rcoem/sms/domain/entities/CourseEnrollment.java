package com.rcoem.sms.domain.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "course_enrollment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseEnrollment {
    @Id
    private String id;

    /**
     * Student id (refers to StudentInfo.id)
     */
    @Column(name = "student_id")
    private String studentId;

    /**
     * Course id (refers to CourseInfo.id)
     */
    @Column(name = "course_id")
    private String courseId;

    @Column(name = "enrolled_at")
    private LocalDateTime enrolledAt;

    /**
     * Helper to create new enrollment
     */
    public static CourseEnrollment of(String studentId, String courseId) {
        return CourseEnrollment.builder()
                .id("ENR" + UUID.randomUUID())
                .studentId(studentId)
                .courseId(courseId)
                .enrolledAt(LocalDateTime.now())
                .build();
    }
}
