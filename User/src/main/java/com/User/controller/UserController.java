package com.User.controller;

import com.User.DTO.LoginRequestDto;
import com.User.DTO.UserRequestDto;
import com.User.entity.User;
import com.User.service.UserService;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/v1")
@AllArgsConstructor
@RequiredArgsConstructor
@RestController
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class UserController {
    UserService userService;
    @PostMapping("/createUser")
    public ResponseEntity<User>createUser(@RequestBody UserRequestDto userRequestDto){
        return ResponseEntity.ok(userService.createUser(userRequestDto));
    }
    @PostMapping("/login")
    public ResponseEntity<User>LoginUser(@RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(userService.loginUser(loginRequestDto));
    }
    @PutMapping("/updateUser")
    public ResponseEntity<User>UpdateUser(@RequestBody long id, UserRequestDto userDto){
        return ResponseEntity.ok(userService.updateUser(id,userDto));
    }

    @DeleteMapping("/deleteUser")
    public ResponseEntity<User>deleteUser(@RequestBody long id){
        return ResponseEntity.ok(userService.deleteUser(id));
    }
}
