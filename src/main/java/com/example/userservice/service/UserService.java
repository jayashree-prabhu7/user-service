package com.example.userservice.service;

import com.example.userservice.dto.LoginRequestDto;
import com.example.userservice.dto.SignUpRequestDto;
import com.example.userservice.exception.UserNotFoundException;
import com.example.userservice.model.Token;
import com.example.userservice.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


public interface UserService {

    public User signUp(SignUpRequestDto signUpRequestDto);
    public Token login(LoginRequestDto loginRequestDto) throws UserNotFoundException;
    public ResponseEntity<Void> logout(String token);
    public User validateToken(String token);

}
