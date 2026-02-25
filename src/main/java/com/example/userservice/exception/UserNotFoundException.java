package com.example.userservice.exception;

import com.example.userservice.model.User;

public class UserNotFoundException extends Exception{


    public UserNotFoundException(String message){
        super(message);
    }

}
