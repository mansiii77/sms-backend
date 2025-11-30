package com.rcoem.sms.application.mapper;

import com.rcoem.sms.application.dto.CourseDetails;
import com.rcoem.sms.domain.entities.CourseInfo;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    public CourseDetails toDto(CourseInfo entity) {
        if (entity == null) return null;
        return CourseDetails.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .createdBy(entity.getCreatedBy()) // MAKE SURE THIS LINE EXISTS
                .capacity(entity.getCapacity())
                .startDate(entity.getStartDate())
                .endDate(entity.getEndDate())
                .build();
    }

    public CourseInfo toEntity(CourseDetails dto) {
        if (dto == null) return null;
        return CourseInfo.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .description(dto.getDescription())
                .createdBy(dto.getCreatedBy()) // MAKE SURE THIS LINE EXISTS
                .capacity(dto.getCapacity())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .build();
    }
}