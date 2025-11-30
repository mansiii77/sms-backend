package com.rcoem.sms.application.services;

import com.rcoem.sms.application.dto.StudentDetails;
import com.rcoem.sms.application.dto.UserDetails;
import com.rcoem.sms.application.mapper.UserMapper;
import com.rcoem.sms.domain.entities.UserInfo;
import com.rcoem.sms.domain.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.UUID;

import static java.util.Objects.nonNull;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private StudentService studentService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails getUserById(String id) {
        return userRepository.findById(id)
                .map(userMapper::toDto)
                .orElse(null);
    }

    @Override
    public UserDetails registerUser(UserDetails userDetails) {
        // duplicate checks
        if (userDetails.getEmail() != null && userRepository.existsByEmail(userDetails.getEmail())) {
            throw new RuntimeException("email already in use");
        }
        if (userDetails.getMobileNumber() != null && userRepository.existsByMobileNumber(userDetails.getMobileNumber())) {
            throw new RuntimeException("mobile number already in use");
        }

        // assign id
        String uid = "USER" + UUID.randomUUID();
        userDetails.setId(uid);

        // hash password before saving (if provided)
        if (userDetails.getPassword() != null && !userDetails.getPassword().isBlank()) {
            String hashed = passwordEncoder.encode(userDetails.getPassword());
            userDetails.setPassword(hashed);
        }

        // persist user entity
        UserInfo saved = userRepository.save(userMapper.toEntity(userDetails));

        // Map back to DTO but do not expose password
        UserDetails result = userMapper.toDto(saved);

        // If this user is a student, also create a Student record.
        if (userDetails.getType() != null && userDetails.getType().equalsIgnoreCase("student")) {
            LocalDate dob = null;
            String dobStr = userDetails.getDateOfBirth(); // this is a String in UserDetails
            if (dobStr != null && !dobStr.isBlank()) {
                try {
                    dob = LocalDate.parse(dobStr); // expects ISO yyyy-MM-dd
                } catch (DateTimeParseException ex) {
                    dob = null;
                }
            }

            StudentDetails sd = StudentDetails.builder()
                    .id(userDetails.getId())
                    .name(userDetails.getName())
                    .email(userDetails.getEmail())
                    .gender(userDetails.getGender())
                    .mobileNumber(userDetails.getMobileNumber())
                    .points(0)
                    .dateOfBirth(dob)
                    .build();

            studentService.createStudent(sd);
        }

        return result;
    }

    @Override
    public UserDetails signInUser(String email, String password) {
        UserInfo user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User Not found"));

        if (nonNull(user.getPassword()) && passwordEncoder.matches(password, user.getPassword())) {
            return userMapper.toDto(user);
        }
        throw new RuntimeException("invalid credentials");
    }

    @Override
    public UserDetails getUserDetails(UserDetails userDetails) {
        return null;
    }

    @Override
    public void updateUserType(UserDetails userDetails) {
        // implement if needed
    }

    @Override
    public UserDetails updateUser(UserDetails userDetails) {
        if (userDetails == null || userDetails.getId() == null) {
            throw new RuntimeException("invalid user data");
        }

        UserInfo existing = userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new RuntimeException("user not found"));

        // duplicate checks only when email/mobile changed
        String newEmail = userDetails.getEmail();
        if (newEmail != null && !newEmail.isBlank() && !newEmail.equalsIgnoreCase(existing.getEmail())) {
            if (userRepository.existsByEmail(newEmail)) {
                throw new RuntimeException("email already in use");
            }
            existing.setEmail(newEmail);
        }

        String newMobile = userDetails.getMobileNumber();
        if (newMobile != null && !newMobile.isBlank() && !newMobile.equals(existing.getMobileNumber())) {
            if (userRepository.existsByMobileNumber(newMobile)) {
                throw new RuntimeException("mobile number already in use");
            }
            existing.setMobileNumber(newMobile);
        }

        // update other fields if provided
        if (userDetails.getName() != null) existing.setName(userDetails.getName());
        if (userDetails.getType() != null) existing.setType(userDetails.getType());
        if (userDetails.getGender() != null) existing.setGender(userDetails.getGender());
        if (userDetails.getDateOfBirth() != null && !userDetails.getDateOfBirth().isBlank()) {
            existing.setDateOfBirth(LocalDate.parse(userDetails.getDateOfBirth()));
        }

        // password update: hash if provided; if null/blank -> keep existing
        if (userDetails.getPassword() != null && !userDetails.getPassword().isBlank()) {
            String hashed = passwordEncoder.encode(userDetails.getPassword());
            existing.setPassword(hashed);
        }

        UserInfo saved = userRepository.save(existing);
        UserDetails result = userMapper.toDto(saved);
        result.setPassword(null);
        return result;
    }
}
