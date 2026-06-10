package com.project.gametrack.service;

import com.project.gametrack.dto.request.UserGameRequestDto;
import com.project.gametrack.dto.response.GameSummaryDto;
import com.project.gametrack.dto.response.UserGameResponseDto;
import com.project.gametrack.exception.ResourceNotFoundException;
import com.project.gametrack.model.Game;
import com.project.gametrack.model.User;
import com.project.gametrack.model.UserGame;
import com.project.gametrack.repository.GameRepository;
import com.project.gametrack.repository.UserGameRepository;
import com.project.gametrack.repository.UserRepository;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceUserGame {

    private final UserGameRepository userGameRepository;
    private final UserRepository userRepository;
    private final GameRepository gameRepository;

    public ServiceUserGame(UserGameRepository userGameRepository,
                           UserRepository userRepository,
                           GameRepository gameRepository) {
        this.userGameRepository = userGameRepository;
        this.userRepository = userRepository;
        this.gameRepository = gameRepository;
    }

    public List<UserGameResponseDto> getAll() {
        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        List<UserGame> userGames = this.userGameRepository.findByUser_Username(username);

        return userGames.stream()
                .map(this::convertDto)
                .toList();
    }

    public UserGameResponseDto getById(Long id) {
        UserGame userGame = this.userGameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("UserGame with id: " + id + " not found"));

        return convertDto(userGame);
    }

    public UserGameResponseDto save(UserGameRequestDto userGameRequestDto) {
        Authentication authentication = 
                SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado."));

        Game game = this.gameRepository.findById(userGameRequestDto.gameId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Game with id: " + userGameRequestDto.gameId() + " not found"));

        UserGame userGame = new UserGame();
        userGame.setStatus(userGameRequestDto.status());
        userGame.setScore(userGameRequestDto.score());
        userGame.setReview(userGameRequestDto.review());
        userGame.setStartedAt(userGameRequestDto.startedAt());
        userGame.setFinishedAt(userGameRequestDto.finishedAt());
        userGame.setMediaUrl(userGameRequestDto.mediaUrl());
        userGame.setUser(user);
        userGame.setGame(game);

        user.addUserGame(userGame);
        game.addUserGame(userGame);

        UserGame result = this.userGameRepository.save(userGame);
        return convertDto(result);
    }

    public UserGameResponseDto update(Long id, UserGameRequestDto userGameRequestDto) {

        UserGame userGame = this.userGameRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("UserGame with id: " + id + " not found"));

        if (userGameRequestDto.status() != null) {
            userGame.setStatus(userGameRequestDto.status());
        }

        if (userGameRequestDto.score() != null) {
            userGame.setScore(userGameRequestDto.score());
        }

        if (userGameRequestDto.review() != null) {
            userGame.setReview(userGameRequestDto.review());
        }

        if (userGameRequestDto.startedAt() != null) {
            userGame.setStartedAt(userGameRequestDto.startedAt());
        }

        if (userGameRequestDto.finishedAt() != null) {
            userGame.setFinishedAt(userGameRequestDto.finishedAt());
        }

        if (userGameRequestDto.mediaUrl() != null) {
            userGame.setMediaUrl(userGameRequestDto.mediaUrl());
        }

        if (userGameRequestDto.gameId() != null) {
            Game game = this.gameRepository.findById(userGameRequestDto.gameId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Game with id: " + userGameRequestDto.gameId() + " not found"));

            userGame.setGame(game);
        }

        UserGame result = this.userGameRepository.save(userGame);
        return convertDto(result);
    }

    public void delete(Long id) {
        UserGame userGame = this.userGameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("UserGame with id: " + id + " not found"));

        this.userGameRepository.delete(userGame);
    }

    private UserGameResponseDto convertDto(UserGame userGame) {
        return new UserGameResponseDto(
            userGame.getId(),
            userGame.getStatus(),
            userGame.getScore(),
            userGame.getReview(),
            userGame.getStartedAt(),
            userGame.getFinishedAt(),
            userGame.getMediaUrl(),
            userGame.getUser() != null
                    ? userGame.getUser().getUsername()
                    : null,
            userGame.getGame() != null
                    ? new GameSummaryDto(
                            userGame.getGame().getId(),
                            userGame.getGame().getTitle(),
                            userGame.getGame().getHeaderUrl()
                    )
                    : null
        );
    }
}