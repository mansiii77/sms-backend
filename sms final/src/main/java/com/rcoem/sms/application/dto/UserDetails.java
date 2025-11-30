package com.rcoem.sms.application.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserDetails {
    private String id;
    private String name;
    private String type;
    private String email;
    private String mobileNumber;
    private String password;
    private String gender;
    private String dateOfBirth; // keep as string
}
