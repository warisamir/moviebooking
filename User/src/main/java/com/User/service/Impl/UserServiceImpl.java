package com.User.service.Impl;

import com.User.DTO.AuthResponseDto;
import com.User.DTO.LoginRequestDto;
import com.User.DTO.UserRequestDto;
import com.User.DTO.UserResponseDto;
import com.User.Enum.Roles;
import com.User.Enum.Status;
import com.User.Repository.UserRepository;
import com.User.entity.User;
import com.User.service.UserService;
import com.User.utility.JwtUtils;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class UserServiceImpl implements UserService {

    UserRepository userRepository;
    PasswordEncoder passwordEncoder;
    JwtUtils jwtUtils;

    private static final String E164_REGEX = "^\\+[1-9]\\d{7,14}$";

    // ================= CREATE USER =================

    @Override
    public UserResponseDto createUser(UserRequestDto dto) {

        if (userRepository.findByEmail(dto.userEmail()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        String phone = normalizePhone(dto.phone());
        validatePhone(phone);

        User user = User.builder()
                .userEmail(dto.userEmail())
                .password(passwordEncoder.encode(dto.password()))
                .phone(phone)
                .Role(
                        dto.roles() == null || dto.roles().isEmpty()
                                ? List.of(Roles.CUSTOMER)
                                : dto.roles()
                )
                .status(dto.status() == null ? Status.ACTIVE : dto.status())
                .build();

        User saved = userRepository.save(user);

        return mapToResponse(saved);
    }

    // ================= LOGIN USER =================

    @Override
    public AuthResponseDto  loginUser(LoginRequestDto request) {
        User user = authenticateUser(request);
        String token = jwtUtils.generateToken(user);

        return new AuthResponseDto(
                token,
                mapToResponse(user)
        );
    }

    private User authenticateUser(LoginRequestDto request) {

        User user = userRepository.findByEmail(request.userEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        return user;
    }

    // ================= UPDATE USER =================

    @Override
    public UserResponseDto updateUser(long id, UserRequestDto dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (dto.phone() != null) {
            String phone = normalizePhone(dto.phone());
            validatePhone(phone);
            user.setPhone(phone);
        }

        if (dto.password() != null) {
            user.setPassword(passwordEncoder.encode(dto.password()));
        }

        if (dto.roles() != null) {
            user.setRole(dto.roles());
        }

        if (dto.status() != null) {
            user.setStatus(dto.status());
        }

        User updated = userRepository.save(user);
        return mapToResponse(updated);
    }

    // ================= DELETE USER =================

    @Override
    public void deleteUser(long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        userRepository.delete(user);
    }

    // ================= MAPPERS =================

    private UserResponseDto mapToResponse(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getUserEmail(),
                user.getPhone(),
                user.getRole(),
                user.getStatus(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }

    // ================= PHONE HELPERS =================

    private String normalizePhone(String phone) {
        phone = phone.replaceAll("[^\\d+]", "");
        if (phone.startsWith("+")) return phone;
        if (phone.startsWith("0")) phone = phone.substring(1);
        return "+91" + phone;
    }

    private void validatePhone(String phone) {
        if (!phone.matches(E164_REGEX)) {
            throw new IllegalArgumentException("Invalid phone number format");
        }
    }
}
