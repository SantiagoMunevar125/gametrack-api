package com.project.gametrack.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "platforms")
@Getter
@Setter
@NoArgsConstructor
public class Platform implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 60)
    private String name;

    @Column(length = 80)
    private String manufacturer;

    @OneToMany(mappedBy = "platform")
    private List<Game> games = new ArrayList<>();

    public void addGame(Game game) {
        games.add(game);
        game.setPlatform(this);
    }
}