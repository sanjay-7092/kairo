package com.io.kairo.datamodel;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GoogleLoginRequest {

    private String googleId;
    private String deviceId;
    private String deviceName;
}
