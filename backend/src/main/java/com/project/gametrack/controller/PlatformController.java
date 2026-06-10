package com.project.gametrack.controller;

import com.project.gametrack.dto.request.PlatformRequestDto;
import com.project.gametrack.dto.response.PlatformResponseDto;
import com.project.gametrack.service.ServicePlatform;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/platforms")
public class PlatformController {

    private final ServicePlatform servicePlatform;

    public PlatformController(ServicePlatform servicePlatform) {
        this.servicePlatform = servicePlatform;
    }

    @GetMapping
    public List<PlatformResponseDto> findAll() {
        return servicePlatform.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlatformResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(servicePlatform.getById(id));
    }

    @PostMapping
    public ResponseEntity<PlatformResponseDto> create(@RequestBody PlatformRequestDto dto) {
        return new ResponseEntity<>(servicePlatform.save(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlatformResponseDto> update(@PathVariable Long id, @RequestBody PlatformRequestDto dto) {
        return ResponseEntity.ok(servicePlatform.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        servicePlatform.delete(id);
        return ResponseEntity.noContent().build();
    }
}