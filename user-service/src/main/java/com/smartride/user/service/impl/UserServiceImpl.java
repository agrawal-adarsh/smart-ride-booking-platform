package com.smartride.user.service.impl;

import com.smartride.common.constants.ErrorCodes;
import com.smartride.common.exception.ConflictException;
import com.smartride.user.dto.request.RegisterUserRequest;
import com.smartride.user.dto.response.UserResponse;
import com.smartride.user.entity.User;
import com.smartride.user.enums.UserRole;
import com.smartride.user.enums.UserStatus;
import com.smartride.user.mapper.UserMapper;
import com.smartride.user.repository.UserRepository;
import com.smartride.user.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse register(RegisterUserRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException(
                    ErrorCodes.USER_EMAIL_ALREADY_EXISTS,
                    "Email already registered.");
        }

        if (userRepository.existsByMobileNumber(request.getMobileNumber())) {
            throw new ConflictException(
                    ErrorCodes.USER_MOBILE_ALREADY_EXISTS,
                    "Mobile number already registered.");
        }

        User user = UserMapper.toEntity(request);

        // BCrypt Security Sprint me add hoga
        user.setPasswordHash(request.getPassword());

        user.setRole(UserRole.CUSTOMER);
        user.setStatus(UserStatus.ACTIVE);

        User savedUser = userRepository.save(user);

        return UserMapper.toResponse(savedUser);
    }
}