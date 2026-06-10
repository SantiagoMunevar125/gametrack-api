package com.project.gametrack.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "games")
@Getter
@Setter
@NoArgsConstructor
public class Game implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String title;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private Integer releaseYear;

    @Column(length = 255)
    private String coverUrl;

    @Column(length = 255)
    private String headerUrl;

    @Column(nullable = false, length = 30)
    private String status; // ACTIVO, INACTIVO, etc. si luego quieres usarlo así

    @Column(length = 100)
    private String developer;

    @ManyToOne
    @JoinColumn(name = "platform_id", nullable = false)
    private Platform platform;

    @ManyToOne
    @JoinColumn(name = "genre_id", nullable = false)
    private Genre genre;

    @OneToMany(mappedBy = "game")
    private List<UserGame> userGames = new ArrayList<>();

    public void addUserGame(UserGame userGame) {
        userGames.add(userGame);
        userGame.setGame(this);
    }
}