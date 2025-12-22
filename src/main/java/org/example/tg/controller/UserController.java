package org.example.tg.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.tg.dto.UserRegistrationDto;
import org.example.tg.dto.UserResponseDto;
import org.example.tg.dto.UserUpdateDto;
import org.example.tg.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Slf4j
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody UserRegistrationDto dto) {
        log.info("POST /api/users - Creating user with email: {}", dto.getEmail());
        UserResponseDto created = service.createUser(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) {
        log.info("GET /api/users/{} - Fetching user", id);
        UserResponseDto user = service.getUserById(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/tag/{userTag}")
    public ResponseEntity<UserResponseDto> getUserByTag(@PathVariable String userTag) {
        log.info("GET /api/users/tag/{} - Fetching user by tag", userTag);
        UserResponseDto user = service.getUserByTag(userTag);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UserResponseDto> getUserByEmail(@PathVariable String email) {
        log.info("GET /api/users/email/{} - Fetching user by email", email);
        UserResponseDto user = service.getUserByEmail(email);
        return ResponseEntity.ok(user);
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        log.info("GET /api/users - Fetching all users");
        List<UserResponseDto> users = service.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/search")
    public ResponseEntity<List<UserResponseDto>> searchUsers(@RequestParam String name) {
        log.info("GET /api/users/search?name={} - Searching users", name);
        List<UserResponseDto> users = service.searchUsersByName(name);
        return ResponseEntity.ok(users);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserUpdateDto dto) {
        log.info("PUT /api/users/{} - Updating user", id);
        UserResponseDto updated = service.updateUser(id, dto);
        return ResponseEntity.ok(updated);
    }

    @PatchMapping("/{id}/online")
    public ResponseEntity<Void> updateOnlineStatus(
            @PathVariable Long id,
            @RequestParam boolean isOnline) {
        log.info("PATCH /api/users/{}/online?isOnline={} - Updating online status", id, isOnline);
        service.updateOnlineStatus(id, isOnline);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        log.info("DELETE /api/users/{} - Deleting user", id);
        service.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/exists/email/{email}")
    public ResponseEntity<Boolean> checkEmailExists(@PathVariable String email) {
        log.info("GET /api/users/exists/email/{} - Checking email existence", email);
        boolean exists = service.existsByEmail(email);
        return ResponseEntity.ok(exists);
    }

    @GetMapping("/exists/tag/{userTag}")
    public ResponseEntity<Boolean> checkUserTagExists(@PathVariable String userTag) {
        log.info("GET /api/users/exists/tag/{} - Checking userTag existence", userTag);
        boolean exists = service.existsByUserTag(userTag);
        return ResponseEntity.ok(exists);
    }
}