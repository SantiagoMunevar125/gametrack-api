package com.project.gametrack.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.gametrack.model.Game;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {

    List<Game> findByStatusIgnoreCase(String status);

    boolean existsByPlatform_Id(Long platformId);

    boolean existsByGenre_Id(Long genreId);
}