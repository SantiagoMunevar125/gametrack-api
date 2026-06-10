package com.project.gametrack.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "user_games")
@Getter
@Setter
@NoArgsConstructor
public class UserGame implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30)
    private String status; // PENDIENTE, EN_PROGRESO, TERMINADO, ABANDONADO

    @Column(nullable = true)
    private Integer score; // por ejemplo de 1 a 10

    @Column(length = 2000)
    private String review;

    private LocalDate startedAt;

    private LocalDate finishedAt;

    @Column(length = 255)
    private String mediaUrl;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "game_id", nullable = false)
    private Game game;
}