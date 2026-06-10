package com.project.gametrack.repository;

import com.project.gametrack.model.Platform;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlatformRepository extends JpaRepository<Platform, Long> {

    boolean existsById(Long id);
}