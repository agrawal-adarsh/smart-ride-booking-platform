package com.smartride.user.mapper;

import com.smartride.user.dto.request.RegisterUserRequest;
import com.smartride.user.dto.response.UserResponse;
import com.smartride.user.entity.User;
import com.smartride.user.enums.UserRole;
import com.smartride.user.enums.UserStatus;

public final class UserMapper {

    private UserMapper() {
    }

    public static User toEntity(RegisterUserRequest request) {

        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setMobileNumber(request.getMobileNumber());

        // Password hashing Security Sprint me hoga.
        user.setPasswordHash(request.getPassword());

        // Default values
        user.setRole(UserRole.CUSTOMER);
        user.setStatus(UserStatus.ACTIVE);

        return user;
    }

    public static UserResponse toResponse(User user) {

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setMobileNumber(user.getMobileNumber());
        response.setRole(user.getRole());
        response.setStatus(user.getStatus());

        return response;
    }

}