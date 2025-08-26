package org.example.repository;

import org.example.entity.UrlMappingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlMappingRepository extends JpaRepository<UrlMappingEntity, Long> {
    boolean existsByCode(String code);

    Optional<UrlMappingEntity> findByCode(String code);
}
