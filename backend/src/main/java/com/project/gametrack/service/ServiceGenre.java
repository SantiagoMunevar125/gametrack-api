package com.project.gametrack.service;

import com.project.gametrack.dto.request.GenreRequestDto;
import com.project.gametrack.dto.response.GenreResponseDto;
import com.project.gametrack.exception.ConflictException;
import com.project.gametrack.exception.ResourceNotFoundException;
import com.project.gametrack.model.Genre;
import com.project.gametrack.repository.GameRepository;
import com.project.gametrack.repository.GenreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceGenre {

    private final GenreRepository genreRepository;
    private final GameRepository gameRepository;

    public ServiceGenre(GenreRepository genreRepository, GameRepository gameRepository) {
        this.genreRepository = genreRepository;
        this.gameRepository = gameRepository;
    }

    public List<GenreResponseDto> getAll() {
        List<Genre> genres = this.genreRepository.findAll();

        return genres.stream()
                .map(this::convertDto)
                .toList();
    }

    public GenreResponseDto getById(Long id) {
        Genre genre = this.genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre with id: " + id + " not found"));

        return convertDto(genre);
    }

    public GenreResponseDto save(GenreRequestDto genreRequestDto) {
        Genre genre = new Genre();
        genre.setName(genreRequestDto.name());
        genre.setDescription(genreRequestDto.description());

        Genre result = this.genreRepository.save(genre);
        return convertDto(result);
    }

    public GenreResponseDto update(Long id, GenreRequestDto genreRequestDto) {
        Genre genre = this.genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre with id: " + id + " not found"));

        if (genreRequestDto.name() != null) genre.setName(genreRequestDto.name());
        if (genreRequestDto.description() != null) genre.setDescription(genreRequestDto.description());

        Genre result = this.genreRepository.save(genre);
        return convertDto(result);
    }

    public void delete(Long id) {
        Genre genre = this.genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Género no encontrado"));

        if (gameRepository.existsByGenre_Id(id)) {
            throw new ConflictException("No se puede eliminar el género porque tiene juegos asociados");
        }

        this.genreRepository.delete(genre);
    }

    private GenreResponseDto convertDto(Genre genre) {
        return new GenreResponseDto(
                genre.getId(),
                genre.getName(),
                genre.getDescription()
        );
    }
}