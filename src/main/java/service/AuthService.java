package service;

import dto.auth.RegisterRequest;
import dto.auth.LoginRequest;
import dto.auth.UserResponse;

public interface AuthService {

    UserResponse register(RegisterRequest request);

    String login(LoginRequest request); // returns JWT token
}
