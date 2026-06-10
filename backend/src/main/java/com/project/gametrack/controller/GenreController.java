package com.project.gametrack.controller;

import com.project.gametrack.dto.request.GenreRequestDto;
import com.project.gametrack.dto.response.GenreResponseDto;
import com.project.gametrack.service.ServiceGenre;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
public class GenreController {

    private final ServiceGenre serviceGenre;

    public GenreController(ServiceGenre serviceGenre) {
        this.serviceGenre = serviceGenre;
    }

    @GetMapping
    public List<GenreResponseDto> findAll() {
        return serviceGenre.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<GenreResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(serviceGenre.getById(id));
    }

    @PostMapping
    public ResponseEntity<GenreResponseDto> create(@RequestBody GenreRequestDto dto) {
        return new ResponseEntity<>(serviceGenre.save(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GenreResponseDto> update(@PathVariable Long id, @RequestBody GenreRequestDto dto) {
        return ResponseEntity.ok(serviceGenre.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        serviceGenre.delete(id);
        return ResponseEntity.noContent().build();
    }
}