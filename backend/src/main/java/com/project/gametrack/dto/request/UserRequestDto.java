package com.project.gametrack.dto.request;

public record UserRequestDto(String name, String username, String email, String password, String role, Boolean active) {
}
