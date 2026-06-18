package com.re.session15.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class RegisterRequest {
    private String fullName;
    private String phone;
    private String email;
    private String address;
    private String username;
    private String password;
}
