package com.example.userservice.service.impl;

import com.example.userservice.dto.LoginRequestDto;
import com.example.userservice.dto.SignUpRequestDto;
import com.example.userservice.exception.UserNotFoundException;
import com.example.userservice.model.Token;
import com.example.userservice.model.User;
import com.example.userservice.repository.UserRepository;
import com.example.userservice.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User signUp(SignUpRequestDto signUpRequestDto) {
         Optional<User> userObject = userRepository.findByEmail(signUpRequestDto.getEmail());
         if(userObject.isPresent()){
               // redirect to login
             return userObject.get();
         }
         User user = new User();

         user.setEmail(signUpRequestDto.getEmail());
         user.setName(signUpRequestDto.getName());
         String encodedPassword = passwordEncoder.encode(signUpRequestDto.getPassword());
         user.setPassword(encodedPassword);
        return userRepository.save(user);
    }

    @Override
    public Token login(LoginRequestDto loginRequestDto) throws UserNotFoundException {
        Optional<User> optionalUser = userRepository.findByEmail(loginRequestDto.getEmail());
        if(optionalUser.isEmpty()){
            //redirect to signup
            throw new UserNotFoundException("User not found for the passed email "+ loginRequestDto.getEmail());

        }
        // validate
        User user = optionalUser.get();
        if(loginRequestDto != null){
            if(loginRequestDto.getPassword().equals(user.getPassword())){

            }
        }
    }

    @Override
    public ResponseEntity<Void> logout(String token) {
        return null;
    }

    @Override
    public User validateToken(String token) {
        return null;
    }
}
