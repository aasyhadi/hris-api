package com.hris.controller;

import com.hris.dto.UserDto;
import com.hris.response.ApiResponse;
import com.hris.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.hris.dto.UpdateRoleRequest;
import com.hris.dto.UserProfileDto;
import com.hris.dto.UpdateProfileRequest;

import com.hris.dto.ChangePasswordRequest;
import org.springframework.security.core.Authentication;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<List<UserDto>> getAll() {
        return new ApiResponse<>(
                true,
                "Users retrieved successfully",
                service.getAll()
        );
    }

    @PutMapping("/{id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<UserDto> updateRole(

            @PathVariable Long id,

            @RequestBody
            UpdateRoleRequest request) {

        return new ApiResponse<>(
                true,
                "User role updated successfully",
                service.updateRole(
                        id,
                        request.getRole())
        );
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<UserDto> getById(
            @PathVariable Long id) {

        return new ApiResponse<>(
                true,
                "User retrieved successfully",
                service.getById(id)
        );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<String> delete(
            @PathVariable Long id) {

        service.delete(id);

        return new ApiResponse<>(
                true,
                "User deleted successfully",
                null
        );
    }

    @PutMapping("/change-password")
    public ApiResponse<String> changePassword(
            Authentication authentication,
            @RequestBody ChangePasswordRequest request) {

        service.changePassword(authentication, request);

        return new ApiResponse<>(
                true,
                "Password changed successfully",
                null
        );
    }

    @GetMapping("/me")
    public ApiResponse<UserProfileDto> profile(
            Authentication authentication) {

        return new ApiResponse<>(
                true,
                "Profile retrieved successfully",
                service.getProfile(authentication)
        );
    }

    @PutMapping("/me")
    public ApiResponse<UserProfileDto> updateProfile(
            Authentication authentication,
            @RequestBody UpdateProfileRequest request) {

        return new ApiResponse<>(
                true,
                "Profile updated successfully",
                service.updateProfile(
                        authentication,
                        request)
        );
    }

}