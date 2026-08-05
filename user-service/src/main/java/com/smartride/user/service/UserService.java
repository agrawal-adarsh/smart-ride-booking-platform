package com.smartride.user.service;

import com.smartride.user.dto.request.RegisterUserRequest;
import com.smartride.user.dto.response.UserResponse;

public interface UserService {

    /**
     * Register a new user.
     *
     * @param request registration request
     * @return registered user details
     */
    UserResponse register(RegisterUserRequest request);

}