package com.project.gametrack.controller;

import com.project.gametrack.dto.request.UserGameRequestDto;
import com.project.gametrack.dto.response.UserGameResponseDto;
import com.project.gametrack.service.ServiceUserGame;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usergames")
public class UserGameController {

    private final ServiceUserGame serviceUserGame;

    public UserGameController(ServiceUserGame serviceUserGame) {
        this.serviceUserGame = serviceUserGame;
    }

    @GetMapping
    public List<UserGameResponseDto> findAll() {
        return serviceUserGame.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserGameResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(serviceUserGame.getById(id));
    }

    @PostMapping
    public ResponseEntity<UserGameResponseDto> create(@RequestBody UserGameRequestDto dto) {
        return new ResponseEntity<>(serviceUserGame.save(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserGameResponseDto> update(@PathVariable Long id, @RequestBody UserGameRequestDto dto) {
        return ResponseEntity.ok(serviceUserGame.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        serviceUserGame.delete(id);
        return ResponseEntity.noContent().build();
    }
}