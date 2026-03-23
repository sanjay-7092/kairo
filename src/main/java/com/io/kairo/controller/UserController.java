package com.io.kairo.controller;

import com.io.kairo.datamodel.User;
import com.io.kairo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("")
    public ResponseEntity<List<User>> getAllUserList() {
        List<User> userList = userService.getAllUsers();
        return new ResponseEntity<>(userList, HttpStatus.ACCEPTED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(
            @PathVariable Long id
    ) {
        User user = userService.getUserById(id);
        return new ResponseEntity<>(user, HttpStatus.ACCEPTED);
    }

    @PostMapping("/create")
    public ResponseEntity<User> createUser(
            @RequestBody User user
    ) {
        User userRes = userService.createUser(user);
        return new ResponseEntity<>(userRes, HttpStatus.CREATED);
    }

    @PostMapping("/update/{id}")
    public ResponseEntity<User> updateUserById(
            @RequestBody User user,
            @PathVariable Long id
    ) {
        User userRes = userService.updateUserById(user, id);
        return new ResponseEntity<>(userRes, HttpStatus.ACCEPTED);
    }

    @PostMapping("/activate/{id}")
    public ResponseEntity<User> activateUser(
            @PathVariable Long id
    ) {
        User userRes = userService.activateUser(id);
        return new ResponseEntity<>(userRes, HttpStatus.ACCEPTED);
    }

    @PostMapping("/deactivate/{id}")
    public ResponseEntity<User> deactivateUser(
            @PathVariable Long id
    ) {
        User userRes = userService.deactivateUser(id);
        return new ResponseEntity<>(userRes, HttpStatus.ACCEPTED);
    }

    /**
     * In most cases users are not allowed to be deleted,
     * we have to deactivate them instead of deletion,
     * Created for SuperAdmin usage only.
     */
    @PostMapping("/delete/{id}")
    public ResponseEntity<Void> deleteUserById(
            @PathVariable Long id
    ) {
        userService.deleteUserById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
