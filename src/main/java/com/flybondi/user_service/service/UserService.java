package com.flybondi.user_service.service;

import com.flybondi.user_service.dto.LoginRequest;
import com.flybondi.user_service.dto.RegisterRequest;
import com.flybondi.user_service.dto.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse register(RegisterRequest request);

    String login(LoginRequest request);

    UserResponse getUserById(Long id);

    List<UserResponse> getAllUsers();
}
