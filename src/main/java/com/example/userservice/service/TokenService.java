package com.example.userservice.service;

import com.example.userservice.model.Token;
import com.example.userservice.model.User;
import org.springframework.stereotype.Service;

@Service
public class TokenService {

    public Token generateToken(User user){
        return new Token();
    }
}
