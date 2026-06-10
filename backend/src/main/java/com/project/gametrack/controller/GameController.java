package com.project.gametrack.controller;

import com.project.gametrack.dto.request.GameRequestDto;
import com.project.gametrack.dto.response.GameResponseDto;
import com.project.gametrack.service.ServiceGame;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final ServiceGame serviceGame;

    public GameController(ServiceGame serviceGame) {
        this.serviceGame = serviceGame;
    }

    @GetMapping
    public List<GameResponseDto> findAll() {
        return serviceGame.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<GameResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(serviceGame.getById(id));
    }

    @PostMapping
    public ResponseEntity<GameResponseDto> create(@RequestBody GameRequestDto dto) {
        return new ResponseEntity<>(serviceGame.save(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GameResponseDto> update(@PathVariable Long id, @RequestBody GameRequestDto dto) {
        return ResponseEntity.ok(serviceGame.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        serviceGame.delete(id);
        return ResponseEntity.noContent().build();
    }
}