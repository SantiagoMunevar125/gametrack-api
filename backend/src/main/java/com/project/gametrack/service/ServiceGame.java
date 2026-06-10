package com.project.gametrack.service;

import com.project.gametrack.dto.request.GameRequestDto;
import com.project.gametrack.dto.response.GameResponseDto;
import com.project.gametrack.exception.ResourceNotFoundException;
import com.project.gametrack.model.Game;
import com.project.gametrack.model.Genre;
import com.project.gametrack.model.Platform;
import com.project.gametrack.repository.GameRepository;
import com.project.gametrack.repository.GenreRepository;
import com.project.gametrack.repository.PlatformRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceGame {

    private final GameRepository gameRepository;
    private final PlatformRepository platformRepository;
    private final GenreRepository genreRepository;

    public ServiceGame(GameRepository gameRepository,
                       PlatformRepository platformRepository,
                       GenreRepository genreRepository) {
        this.gameRepository = gameRepository;
        this.platformRepository = platformRepository;
        this.genreRepository = genreRepository;
    }

    public List<GameResponseDto> getAll() {
        return gameRepository.findByStatusIgnoreCase("ACTIVO")
                .stream()
                .map(this::convertDto)
                .toList();
    }

    public GameResponseDto getById(Long id) {
        Game game = this.gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game with id: " + id + " not found"));

        return convertDto(game);
    }

    public GameResponseDto save(GameRequestDto gameRequestDto) {
        Platform platform = this.platformRepository.findById(gameRequestDto.platformId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Platform with id: " + gameRequestDto.platformId() + " not found"));

        Genre genre = this.genreRepository.findById(gameRequestDto.genreId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Genre with id: " + gameRequestDto.genreId() + " not found"));

        Game game = new Game();
        game.setTitle(gameRequestDto.title());
        game.setDescription(gameRequestDto.description());
        game.setReleaseYear(gameRequestDto.releaseYear());

        game.setCoverUrl(gameRequestDto.coverUrl());
        game.setHeaderUrl(gameRequestDto.headerUrl());

        game.setStatus(gameRequestDto.status());
        game.setDeveloper(gameRequestDto.developer());
        game.setPlatform(platform);
        game.setGenre(genre);

        Game result = this.gameRepository.save(game);
        return convertDto(result);
    }

    public GameResponseDto update(Long id, GameRequestDto gameRequestDto) {
        Game game = this.gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game with id: " + id + " not found"));

        if (gameRequestDto.title() != null) game.setTitle(gameRequestDto.title());
        if (gameRequestDto.description() != null) game.setDescription(gameRequestDto.description());
        if (gameRequestDto.releaseYear() != null) game.setReleaseYear(gameRequestDto.releaseYear());

        if (gameRequestDto.coverUrl() != null) game.setCoverUrl(gameRequestDto.coverUrl());

        if (gameRequestDto.headerUrl() != null) game.setHeaderUrl(gameRequestDto.headerUrl());

        if (gameRequestDto.status() != null) game.setStatus(gameRequestDto.status());
        if (gameRequestDto.developer() != null) game.setDeveloper(gameRequestDto.developer());

        if (gameRequestDto.platformId() != null) {
            Platform platform = this.platformRepository.findById(gameRequestDto.platformId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Platform with id: " + gameRequestDto.platformId() + " not found"));
            game.setPlatform(platform);
        }

        if (gameRequestDto.genreId() != null) {
            Genre genre = this.genreRepository.findById(gameRequestDto.genreId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Genre with id: " + gameRequestDto.genreId() + " not found"));
            game.setGenre(genre);
        }

        Game result = this.gameRepository.save(game);
        return convertDto(result);
    }

    public void delete(Long id) {
        Game game = this.gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game with id: " + id + " not found"));

        this.gameRepository.delete(game);
    }

    private GameResponseDto convertDto(Game game) {
        return new GameResponseDto(
                game.getId(),
                game.getTitle(),
                game.getDescription(),
                game.getReleaseYear(),
                game.getCoverUrl(),
                game.getHeaderUrl(),
                game.getStatus(),
                game.getDeveloper(),

                game.getPlatform() != null
                        ? game.getPlatform().getId()
                        : null,

                game.getPlatform() != null
                        ? game.getPlatform().getName()
                        : null,

                game.getGenre() != null
                        ? game.getGenre().getId()
                        : null,

                game.getGenre() != null
                        ? game.getGenre().getName()
                        : null
        );
    }
}