package org.example.tg.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.tg.dto.UserRegistrationDto;
import org.example.tg.dto.UserResponseDto;
import org.example.tg.dto.UserUpdateDto;
import org.example.tg.exception.DuplicateResourceException;
import org.example.tg.exception.ResourceNotFoundException;
import org.example.tg.mapper.UserMapper;
import org.example.tg.model.User;
import org.example.tg.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class UserService {
    private final UserMapper mapper;
    private final UserRepository repo;
    private final PasswordEncoder pass;

    public UserService( UserMapper mapper, UserRepository repo, PasswordEncoder pass) {
        this.mapper = mapper;
        this.repo = repo;
        this.pass = pass;
    }

    @Transactional
    public UserResponseDto createUser(UserRegistrationDto dto) {
        log.info("Creating new user with email: {}", dto.getEmail());

        if (repo.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Email already exists: " + dto.getEmail());
        }

        if (repo.existsByUserTag(dto.getUserTag())) {
            throw new DuplicateResourceException("UserTag already exists: " + dto.getUserTag());
        }

        User user = mapper.toUser(dto);
        user.setPassword(pass.encode(dto.getPassword()));

        User savedUser = repo.save(user);

        log.info("User created successfully with ID: {}", savedUser.getId());
        return mapper.toResponseDto(savedUser);
    }

    @Transactional(readOnly = true)
    public UserResponseDto getUserById(Long id) {
        log.debug("Fetching user by ID: {}", id);

        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));

        return mapper.toResponseDto(user);
    }

    @Transactional(readOnly = true)
    public UserResponseDto getUserByTag(String userTag) {
        log.debug("Fetching user by userTag: {}", userTag);

        User user = repo.findByUserTag(userTag)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with tag: " + userTag));

        return mapper.toResponseDto(user);
    }

    @Transactional(readOnly = true)
    public UserResponseDto getUserByEmail(String email) {
        log.debug("Fetching user by email: {}", email);

        User user = repo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

        return mapper.toResponseDto(user);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto> getAllUsers() {
        log.debug("Fetching all users");

        return repo.findAll()
                .stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto> searchUsersByName(String name) {
        log.debug("Searching users by name: {}", name);

        return repo.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name)
                .stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    @Transactional
    public UserResponseDto updateUser(Long id, UserUpdateDto dto) {
        log.info("Updating user with ID: {}", id);

        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));

        mapper.updateEntityFromDto(dto, user);

        User updatedUser = repo.save(user);

        log.info("User updated successfully with ID: {}", id);
        return mapper.toResponseDto(updatedUser);
    }

    @Transactional
    public void updateOnlineStatus(Long userId, boolean isOnline) {
        log.debug("Updating online status for user ID: {} to {}", userId, isOnline);

        User user = repo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

        user.setIsOnline(isOnline);

        if (!isOnline) {
            user.setLastSeen(LocalDateTime.now());
        }

        repo.save(user);
    }

    @Transactional
    public void deleteUser(Long id) {
        log.info("Soft deleting user with ID: {}", id);

        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));

        user.setIsActive(false);
        user.setIsOnline(false);

        repo.save(user);

        log.info("User soft deleted successfully with ID: {}", id);
    }

    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return repo.existsByEmail(email);
    }

    @Transactional(readOnly = true)
    public boolean existsByUserTag(String userTag) {
        return repo.existsByUserTag(userTag);
    }
}