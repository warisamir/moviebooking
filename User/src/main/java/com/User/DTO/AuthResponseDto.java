package com.User.DTO;

public record AuthResponseDto(
        String accessToken,
        UserResponseDto user
) {}

