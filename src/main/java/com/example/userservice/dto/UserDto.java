package com.example.userservice.dto;

import com.example.userservice.model.Role;
import com.example.userservice.model.User;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserDto {
     private String name;
     private String email;
     private List<Role> roles;


     public static UserDto from(User user){
          if(user == null){
               return null;
          }
        UserDto userDto = new UserDto();
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        return  userDto;
     }
}
