package com.rcoem.sms.application.dto.auth;

import lombok.Data;

@Data
public class JwtResponse {
    private String token;
    private String tokenType = "Bearer";
    private String id;
    private String email;
    private String name;
    private String userType; // CHANGED from 'type' to 'userType'

    public JwtResponse(String token, String id, String email, String name, String userType) {
        this.token = token;
        this.id = id;
        this.email = email;
        this.name = name;
        this.userType = userType;
    }
}