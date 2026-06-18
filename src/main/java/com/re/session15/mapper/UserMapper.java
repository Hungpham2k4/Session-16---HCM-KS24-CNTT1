package com.re.session15.mapper;

import com.re.session15.dto.UserLoginDto;
import com.re.session15.dto.request.RegisterRequest;
import com.re.session15.dto.response.RegisterResponse;
import com.re.session15.entity.User;

public interface UserMapper {
    UserLoginDto toUserLogin(Object userPrincipal);
    User toUserRegister(RegisterRequest registerRequest, String encodedPassword);
    RegisterResponse toRegisterResponse(User user);
}
