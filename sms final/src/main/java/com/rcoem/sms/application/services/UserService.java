package com.rcoem.sms.application.services;

import com.rcoem.sms.application.dto.UserDetails;

public interface UserService {
    UserDetails registerUser(UserDetails userDetails);
    UserDetails signInUser(String email, String password);
    UserDetails getUserById(String id);
    UserDetails getUserDetails(UserDetails userDetails);
    void updateUserType(UserDetails userDetails);

    /**
     * Update a user's profile. The supplied UserDetails must include the id.
     * Fields provided will overwrite the stored values. Password will be hashed if provided.
     */
    UserDetails updateUser(UserDetails userDetails);
}
