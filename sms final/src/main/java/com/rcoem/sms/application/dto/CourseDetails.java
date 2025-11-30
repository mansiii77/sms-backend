package com.rcoem.sms.application.dto;

import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class CourseDetails {
    private String id;
    private String title;
    private String description;
    private String createdBy;
    private Integer capacity;
    private LocalDate startDate;
    private LocalDate endDate;
}