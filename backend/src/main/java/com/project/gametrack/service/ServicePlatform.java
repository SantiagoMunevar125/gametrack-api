package com.project.gametrack.service;

import com.project.gametrack.dto.request.PlatformRequestDto;
import com.project.gametrack.dto.response.PlatformResponseDto;
import com.project.gametrack.exception.ResourceNotFoundException;
import com.project.gametrack.model.Platform;
import com.project.gametrack.repository.PlatformRepository;
import org.springframework.stereotype.Service;
import com.project.gametrack.repository.GameRepository;
import com.project.gametrack.exception.ConflictException;

import java.util.List;

@Service
public class ServicePlatform {

    private final PlatformRepository platformRepository;
    private final GameRepository gameRepository;

    public ServicePlatform(PlatformRepository platformRepository, GameRepository gameRepository) {
        this.platformRepository = platformRepository;
        this.gameRepository = gameRepository;
    }

    public List<PlatformResponseDto> getAll() {
        List<Platform> platforms = this.platformRepository.findAll();

        return platforms.stream()
                .map(this::convertDto)
                .toList();
    }

    public PlatformResponseDto getById(Long id) {
        Platform platform = this.platformRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Platform with id: " + id + " not found"));

        return convertDto(platform);
    }

    public PlatformResponseDto save(PlatformRequestDto platformRequestDto) {
        Platform platform = new Platform();
        platform.setName(platformRequestDto.name());
        platform.setManufacturer(platformRequestDto.manufacturer());

        Platform result = this.platformRepository.save(platform);
        return convertDto(result);
    }

    public PlatformResponseDto update(Long id, PlatformRequestDto platformRequestDto) {
        Platform platform = this.platformRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Platform with id: " + id + " not found"));

        if (platformRequestDto.name() != null) platform.setName(platformRequestDto.name());
        if (platformRequestDto.manufacturer() != null) platform.setManufacturer(platformRequestDto.manufacturer());

        Platform result = this.platformRepository.save(platform);
        return convertDto(result);
    }

    public void delete(Long id) {
        Platform platform = platformRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Plataforma no encontrada"));

        if (gameRepository.existsByPlatform_Id(id)) {
            throw new ConflictException("No se puede eliminar la plataforma porque tiene juegos asociados");
        }

        platformRepository.delete(platform);
    }

    private PlatformResponseDto convertDto(Platform platform) {
        return new PlatformResponseDto(
                platform.getId(),
                platform.getName(),
                platform.getManufacturer()
        );
    }
}