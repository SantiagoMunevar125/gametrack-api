package com.project.gametrack.dto.response;

import java.time.LocalDate;

public record UserGameResponseDto(
        Long id,
        String status,
        Integer score,
        String review,
        LocalDate startedAt,
        LocalDate finishedAt,
        String mediaUrl,
        String user,
        GameSummaryDto game
) {
}