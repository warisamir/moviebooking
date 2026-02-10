package com.User.DTO;

import com.User.Enum.Roles;
import com.User.Enum.Status;

import java.time.LocalDateTime;
import java.util.List;

public record UserResponseDto(
        Long id,
        String userEmail,
        String phone,
        List<Roles> roles,
        Status status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

}
