package com.io.kairo.datamodel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class SignUpResponse {

    private String accessToken;
    private String refreshToken;
    private UserResponse userResponse;
    private String message;
}
