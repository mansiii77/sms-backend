package com.rcoem.sms.application.dto;

import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class StudentDetails {
    private String id;
    private String rollNo;
    private String name;
    private String course;
    private String email;
    private String mobileNumber;
    private String department;
    private String gender;
    private LocalDate dateOfBirth;
    private Integer points;
}
