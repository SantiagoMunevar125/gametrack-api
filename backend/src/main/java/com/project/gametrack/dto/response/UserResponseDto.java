package com.project.gametrack.dto.response;

import java.time.LocalDateTime;

public record UserResponseDto(Long id, String name, String username, String email,  String role, Boolean active, LocalDateTime createdAt) {
}
