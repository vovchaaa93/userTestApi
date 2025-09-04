package com.vladimirlubsky.user_api.service;

import com.vladimirlubsky.user_api.dto.UserRequest;
import com.vladimirlubsky.user_api.dto.UserResponse;

import java.util.UUID;

public interface UserService {
    UserResponse createUser(UserRequest userRequest);
    UserResponse getUserById(UUID userId);
    UserResponse updateUser(UUID userId, UserRequest userRequest);
    void deleteUser(UUID userId);
}