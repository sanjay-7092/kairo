package com.io.kairo.datamodel;


import com.io.kairo.enums.AuthProvider;
import com.io.kairo.enums.UserRoles;
import com.io.kairo.enums.UserStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User {

    private Long id;
    private String userName;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String providerId;
    private UserStatus status;
    private UserRoles userRole;
    private AuthProvider authProvider;


}
