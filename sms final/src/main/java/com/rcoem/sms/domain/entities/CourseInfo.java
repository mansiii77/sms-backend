package com.rcoem.sms.domain.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "course_info")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString  // ADD THIS
public class CourseInfo {
    @Id
    private String id;

    private String title;

    @Column(length = 2000)
    private String description;

    /**
     * user id of the creator (teacher/admin). Not a foreign key object to keep things simple.
     */
    private String createdBy;

    /**
     * Optional capacity - maximum number of students
     */
    private Integer capacity;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;
}