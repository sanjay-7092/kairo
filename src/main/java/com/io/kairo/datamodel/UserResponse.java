package com.io.kairo.datamodel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
@Builder
public class UserResponse {

    private boolean isLoggedIn;
    private String token;
    private ZonedDateTime generatedAt;

}
