package com.project.gametrack.dto.request;

public record GameRequestDto(
        String title,
        String description,
        Integer releaseYear,
        String coverUrl,
        String headerUrl,
        String status,
        String developer,
        Long platformId,
        Long genreId
) {}
