package com.project.gametrack.dto.response;

public record GameResponseDto(
        Long id,
        String title,
        String description,
        Integer releaseYear,
        String coverUrl,
        String headerUrl,
        String status,
        String developer,
        Long platformId,
        String platform,
        Long genreId,
        String genre
) {}