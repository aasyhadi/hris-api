package com.hris.service;

import com.hris.dto.UserDto;
import com.hris.entity.User;
import com.hris.repository.UserRepository;
import org.springframework.stereotype.Service;

import com.hris.entity.Role;
import com.hris.exception.ResourceNotFoundException;
import com.hris.dto.UserProfileDto;
import com.hris.dto.UpdateProfileRequest;

import com.hris.dto.ChangePasswordRequest;
import com.hris.entity.User;
import com.hris.exception.BadRequestException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.Authentication;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository repository,
            PasswordEncoder passwordEncoder) {

        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserDto> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    private UserDto toDto(User user) {
        return new UserDto(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole().name()
        );
    }

    public UserDto updateRole(
            Long userId,
            String roleName) {

        User user = repository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        user.setRole(
                Role.valueOf(
                        roleName.toUpperCase()));

        User updated = repository.save(user);

        return toDto(updated);
    }

    public UserDto getById(Long id) {

        User user = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        return toDto(user);
    }

    public void delete(Long id) {

        User user = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        repository.delete(user);
    }

    public void changePassword(
            Authentication authentication,
            ChangePasswordRequest request) {

        String email = authentication.getName();

        User user = repository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        if (!passwordEncoder.matches(
                request.getOldPassword(),
                user.getPassword())) {

            throw new BadRequestException(
                    "Old password is incorrect");
        }

        if (request.getNewPassword() == null ||
                request.getNewPassword().length() < 8) {

            throw new BadRequestException(
                    "New password must be at least 8 characters");
        }

        user.setPassword(
                passwordEncoder.encode(
                        request.getNewPassword()));

        repository.save(user);
    }

    public UserProfileDto getProfile(
            Authentication authentication) {

        String email = authentication.getName();

        User user = repository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        return new UserProfileDto(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole().name()
        );
    }

    public UserProfileDto updateProfile(
            Authentication authentication,
            UpdateProfileRequest request) {

        String email = authentication.getName();

        User user = repository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        if (request.getFullName() == null ||
                request.getFullName().isBlank()) {

            throw new BadRequestException(
                    "Full name cannot be empty");
        }

        user.setFullName(request.getFullName());

        User updated = repository.save(user);

        return new UserProfileDto(
                updated.getId(),
                updated.getFullName(),
                updated.getEmail(),
                updated.getRole().name()
        );
    }

    
}