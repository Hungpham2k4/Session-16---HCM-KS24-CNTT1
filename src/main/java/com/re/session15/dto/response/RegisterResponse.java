package com.re.session15.dto.response;

import com.re.session15.dto.UserRegisterDto;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class RegisterResponse {
    private String status;
    private String message;
    private UserRegisterDto userRegisterDto;
}
