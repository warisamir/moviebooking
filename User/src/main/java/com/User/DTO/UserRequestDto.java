package com.User.DTO;

import com.User.Enum.Roles;
import com.User.Enum.Status;

import java.util.List;

public record UserRequestDto(
        String userEmail,
        String password,
        List<Roles> roles,
        Status status,
        String phone
) {
}