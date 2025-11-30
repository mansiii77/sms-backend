package com.rcoem.sms.intefaces;

import com.rcoem.sms.application.dto.UserDetails;
import com.rcoem.sms.application.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UsersController {

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<UserDetails> getUser(@PathVariable String id) {
        UserDetails u = userService.getUserById(id);
        if (u == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(u);
    }

    /**
     * Update user profile (safe update).
     * Only fields provided in the body will be updated (except id).
     * Password will be updated only if provided — it will be hashed by the service.
     */
    @PutMapping("/{id}")
    public ResponseEntity<UserDetails> updateUser(@PathVariable String id, @RequestBody UserDetails userDetails) {
        // ensure path id is used
        userDetails.setId(id);

        // check user exists
        UserDetails existing = userService.getUserById(id);
        if (existing == null) return ResponseEntity.notFound().build();

        try {
            UserDetails updated = userService.updateUser(userDetails);
            if (updated != null) updated.setPassword(null); // extra safety
            return ResponseEntity.ok(updated);
        } catch (RuntimeException ex) {
            // GlobalExceptionHandler will map runtime exceptions to 400; return same here
            return ResponseEntity.badRequest().build();
        }
    }
}
