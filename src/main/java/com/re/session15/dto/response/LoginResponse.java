package com.re.session15.dto.response;

import com.re.session15.dto.UserLoginDto;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter @Setter
public class LoginResponse {
    private String status;
    private String message;
    private UserLoginDto userLoginDto;
}
