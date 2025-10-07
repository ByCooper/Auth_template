package com.bycooper.auth.controller;

import com.bycooper.auth.auth.PreAuthorize;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(@RequestAttribute String userEmail) {
        // userEmail автоматически устанавливается из интерцептора
        return ResponseEntity.ok("{\"email\": \"" + userEmail + "\"}");
    }

    @PreAuthorize(roles = {"ROLE_ADMIN"})
    @GetMapping("/admin")
    public ResponseEntity<?> adminEndpoint() {
        return ResponseEntity.ok("{\"message\": \"Admin access granted\"}");
    }

    @PreAuthorize(roles = {"ROLE_USER", "ROLE_ADMIN"})
    @GetMapping("/user")
    public ResponseEntity<?> userEndpoint() {
        return ResponseEntity.ok("{\"message\": \"User access granted\"}");
    }
}
