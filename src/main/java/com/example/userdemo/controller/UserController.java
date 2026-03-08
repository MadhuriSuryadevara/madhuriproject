package com.example.userdemo.controller;

import com.example.userdemo.dto.UserRegistrationRequest;
import com.example.userdemo.dto.UserRegistrationResponse;
import com.example.userdemo.exception.EmailAlreadyExistsException;
import com.example.userdemo.exception.InvalidAgeException;
import com.example.userdemo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/registeruser")
    public ResponseEntity<UserRegistrationResponse> registerUser(@RequestBody UserRegistrationRequest userRegistrationRequest) throws InvalidAgeException, EmailAlreadyExistsException {
       UserRegistrationResponse response = userService.registerUser(userRegistrationRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}
