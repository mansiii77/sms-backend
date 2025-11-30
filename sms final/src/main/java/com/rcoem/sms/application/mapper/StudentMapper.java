package com.rcoem.sms.application.mapper;

import com.rcoem.sms.application.dto.StudentDetails;
import com.rcoem.sms.domain.entities.StudentInfo;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public StudentDetails toDto(StudentInfo entity) {
        if (entity == null) return null;
        return StudentDetails.builder()
                .id(entity.getId())
                .rollNo(entity.getRollNo())
                .name(entity.getName())
                .course(entity.getCourse())
                .email(entity.getEmail())
                .mobileNumber(entity.getMobileNumber())
                .department(entity.getDepartment())
                .gender(entity.getGender())
                .dateOfBirth(entity.getDateOfBirth())
                .points(entity.getPoints())
                .build();
    }

    public StudentInfo toEntity(StudentDetails dto) {
        if (dto == null) return null;
        return StudentInfo.builder()
                .id(dto.getId())
                .rollNo(dto.getRollNo())
                .name(dto.getName())
                .course(dto.getCourse())
                .email(dto.getEmail())
                .mobileNumber(dto.getMobileNumber())
                .department(dto.getDepartment())
                .gender(dto.getGender())
                .dateOfBirth(dto.getDateOfBirth())
                .points(dto.getPoints())
                .build();
    }
}
