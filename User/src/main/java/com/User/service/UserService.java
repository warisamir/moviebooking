package com.User.service;

import com.User.DTO.LoginRequestDto;
import com.User.DTO.UserRequestDto;
import com.User.DTO.UserResponseDto;
import com.User.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public interface UserService {
    public UserResponseDto createUser(@RequestBody  UserRequestDto userRequestDto);
    public UserResponseDto updateUser(@RequestBody  long id,UserRequestDto userRequestDto);
    public ResponseEntity<User>loginUser(@RequestBody LoginRequestDto loginRequestDto);
    public ResponseEntity<User> deleteUser(@RequestBody long id);
}
