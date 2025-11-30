package com.rcoem.sms.domain.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "user_info")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserInfo {
    @Id
    private String id;

    private String name;
    private String type;
    private String email;
    private String mobileNumber;

    // hashed password
    private String password;

    private String gender;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    // optional field, keep if needed
    private Integer points;
}
