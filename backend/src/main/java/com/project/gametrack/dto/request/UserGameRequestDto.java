package com.project.gametrack.dto.request;

import java.time.LocalDate;

public record UserGameRequestDto(String status, Integer score, String review, LocalDate startedAt, LocalDate finishedAt, String mediaUrl, Long gameId) {
}
