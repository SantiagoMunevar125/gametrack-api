package com.project.gametrack.service;

import com.project.gametrack.dto.request.UserRequestDto;
import com.project.gametrack.dto.response.UserResponseDto;
import com.project.gametrack.exception.ResourceNotFoundException;
import com.project.gametrack.model.User;
import com.project.gametrack.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceUser {

    private final UserRepository userRepository;

    public ServiceUser(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponseDto> getAll() {
        List<User> users = this.userRepository.findAll();

        return users.stream()
                .map(this::convertDto)
                .toList();
    }

    public UserResponseDto getById(Long id) {
        User user = this.userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id: " + id + " not found"));

        return convertDto(user);
    }

    public UserResponseDto save(UserRequestDto userRequestDto) {
        User user = new User();
        user.setName(userRequestDto.name());
        user.setUsername(userRequestDto.username());
        user.setEmail(userRequestDto.email());
        user.setPassword(userRequestDto.password());
        user.setRole(userRequestDto.role() != null ? userRequestDto.role() : "USER");
        user.setActive(userRequestDto.active() != null ? userRequestDto.active() : true);

        User result = this.userRepository.save(user);
        return convertDto(result);
    }

    public UserResponseDto update(Long id, UserRequestDto userRequestDto) {
        User user = this.userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id: " + id + " not found"));

        if (userRequestDto.name() != null) user.setName(userRequestDto.name());
        if (userRequestDto.username() != null) user.setUsername(userRequestDto.username());
        if (userRequestDto.email() != null) user.setEmail(userRequestDto.email());
        if (userRequestDto.password() != null) user.setPassword(userRequestDto.password());
        if (userRequestDto.role() != null) user.setRole(userRequestDto.role());
        if (userRequestDto.active() != null) user.setActive(userRequestDto.active());

        User result = this.userRepository.save(user);
        return convertDto(result);
    }

    public void delete(Long id) {
        User user = this.userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id: " + id + " not found"));

        this.userRepository.delete(user);
    }

    private UserResponseDto convertDto(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                user.getActive(),
                user.getCreatedAt()
        );
    }
}