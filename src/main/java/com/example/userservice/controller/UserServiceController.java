package com.example.userservice.controller;

import com.example.userservice.dto.LogoutRequestDto;
import com.example.userservice.dto.SignUpRequestDto;
import com.example.userservice.dto.LoginRequestDto;
import com.example.userservice.dto.UserDto;
import com.example.userservice.model.Token;
import com.example.userservice.model.User;
import com.example.userservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserServiceController {
    //SIGNup
    //login

    private UserService userService;

    public UserServiceController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public Token login(@RequestBody LoginRequestDto loginRequestDto){

        userService.login(loginRequestDto);

        return new Token();
    }

    @PostMapping("/signup")
    public UserDto signUp(@RequestBody SignUpRequestDto signUpRequestDto){
        User user = userService.signUp(signUpRequestDto);
        // Convert user obj to UserDTO and return
        return  UserDto.from(user);

    }

    @GetMapping("/logout")
    public ResponseEntity<Void> logOut(@RequestBody LogoutRequestDto logoutRequestDto){
        return null;
    }

    @GetMapping("/validate")
    public User validateToken(@PathVariable String token){
           return new User();
    }
}
