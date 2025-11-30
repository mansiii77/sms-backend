package com.rcoem.sms.application.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {
    @NotBlank
    private String name;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(min = 6, message = "password must be at least 6 characters")
    private String password;

    // "student" or "teacher" etc
    @NotBlank
    private String type;

    private String gender;

    // simple mobile pattern (adjust to your needs)
    @Pattern(regexp = "^[0-9]{10}$", message = "invalid mobile number")
    private String mobileNumber;

    // date-of-birth as string ISO yyyy-MM-dd
    private String dateOfBirth;
}
