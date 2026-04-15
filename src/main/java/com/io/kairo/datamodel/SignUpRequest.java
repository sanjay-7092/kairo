package com.io.kairo.datamodel;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpRequest {

    private String username;
    private String email;
    private String password;
    private String deviceId;
    private String deviceName;
}
