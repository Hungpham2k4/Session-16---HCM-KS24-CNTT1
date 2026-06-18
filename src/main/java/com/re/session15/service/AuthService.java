package com.re.session15.service;

import com.re.session15.dto.request.LoginRequest;
import com.re.session15.dto.request.RegisterRequest;
import com.re.session15.dto.response.LoginResponse;
import com.re.session15.dto.response.RegisterResponse;

public interface AuthService {
    LoginResponse handleLogin(LoginRequest loginRequest);
    RegisterResponse handleRegister(RegisterRequest registerRequest);
}
