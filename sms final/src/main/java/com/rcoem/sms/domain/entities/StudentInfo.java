package com.rcoem.sms.domain.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "student_info")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentInfo {
    @Id
    private String id;

    private String rollNo;
    private String name;
    private String course;
    private String email;
    private String mobileNumber;
    private String department;
    private String gender;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    private Integer points;
}
