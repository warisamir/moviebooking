package com.User.service.Impl;

import com.User.DTO.LoginRequestDto;
import com.User.DTO.UserRequestDto;
import com.User.DTO.UserResponseDto;
import com.User.Repository.UserRepository;
import com.User.entity.User;
import com.User.service.UserService;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true,level = AccessLevel.PRIVATE)
public class UserServiceImpl implements UserService {
    UserRepository userRepository;
    PasswordEncoder passwordEncoder;
    private static final String E164_REGEX = "^\\+[1-9]\\d{7,14}$";
    public UserResponseDto createUser(UserRequestDto userRequestDto){
        try {
            String userEmail = userRequestDto.userEmail();
            if (userRepository.findByEmail(userEmail).isPresent()) {
                throw new RuntimeException("user already existed");
            }

            User user = User.builder()
                    .userEmail(userRequestDto.userEmail())
                    .password(passwordEncoder.encode(userRequestDto.password()))
                    .Role(userRequestDto.roles())
                    .status(userRequestDto.status())
                    .phone(normalizePhone(userRequestDto.phone()))
                    .build();

            return ResponseEntity.ok();
        }
        catch (Exception ex){

        }
    }
    public ResponseEntity<User> loginUser(LoginRequestDto loginRequestDto){

        return ResponseEntity.ok();
    }
    public UserResponseDto updateUser(long id, UserRequestDto userRequestDto){

        return ResponseEntity.ok();
    }
    public ResponseEntity<User> deleteUser(long id){

        return ResponseEntity.ok();
    }

    public String normalizePhone(String phone) {
        phone = phone.replaceAll("[^\\d+]", "");
        if (phone.startsWith("+")) {
            return phone;
        }
        if (phone.startsWith("0")) {
            phone = phone.substring(1);
        }
        return "+91" + phone;
    }
    public void validatePhone(String phone) {
        if (!phone.matches(E164_REGEX)) {
            throw new IllegalArgumentException("Invalid phone number format");
        }
    }
}
