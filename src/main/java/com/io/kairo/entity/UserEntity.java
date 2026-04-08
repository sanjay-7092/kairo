package com.io.kairo.entity;

import com.io.kairo.enums.AuthProvider;
import com.io.kairo.enums.UserRoles;
import com.io.kairo.enums.UserStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String userName;
    private String firstName;
    private String lastName;
    private String email;
    private String password; //this can be null for google-only user
    @Column(name="google_id",unique = true)
    private String providerId; //stores the unique ID of the google
    @Enumerated(value = EnumType.STRING)
    private UserStatus status;
    @Enumerated(value = EnumType.STRING)
    private UserRoles userRole;
    @Enumerated(EnumType.STRING)
    private AuthProvider authProvider;

}
