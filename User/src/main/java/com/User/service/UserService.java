package com.User.service;

import com.User.DTO.AuthResponseDto;
import com.User.DTO.LoginRequestDto;
import com.User.DTO.UserRequestDto;
import com.User.DTO.UserResponseDto;
import com.User.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public interface UserService {
    public UserResponseDto createUser(@RequestBody  UserRequestDto userRequestDto);
    public UserResponseDto updateUser(@PathVariable long id,@RequestBody UserRequestDto userRequestDto);
    public AuthResponseDto loginUser(@RequestBody LoginRequestDto loginRequestDto);
    public void deleteUser(@PathVariable long id);
}
