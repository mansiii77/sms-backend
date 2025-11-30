package com.rcoem.sms.application.mapper;

import com.rcoem.sms.application.dto.UserDetails;
import com.rcoem.sms.domain.entities.UserInfo;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class UserMapper {

    public UserDetails toDto(UserInfo entity) {
        if (entity == null) return null;

        return UserDetails.builder()
                .id(entity.getId())
                .name(entity.getName())
                .type(entity.getType())
                .email(entity.getEmail())
                .mobileNumber(entity.getMobileNumber())
                // DO NOT expose hashed password to clients
                .password(null)
                .gender(entity.getGender())
                .dateOfBirth(entity.getDateOfBirth() != null ? entity.getDateOfBirth().toString() : null)
                .build();
    }

    public UserInfo toEntity(UserDetails dto) {
        if (dto == null) return null;

        return UserInfo.builder()
                .id(dto.getId())
                .name(dto.getName())
                .type(dto.getType())
                .email(dto.getEmail())
                .mobileNumber(dto.getMobileNumber())
                // password here will be whatever is present on DTO (service should set hashed password before calling save)
                .password(dto.getPassword())
                .gender(dto.getGender())
                .dateOfBirth(dto.getDateOfBirth() != null ? LocalDate.parse(dto.getDateOfBirth()) : null)
                .build();
    }
}
