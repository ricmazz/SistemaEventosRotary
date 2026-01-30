package br.com.rotary.sistemaeventos.core.repository;

import br.com.rotary.sistemaeventos.core.domain.RotaryYear;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RotaryYearRepository extends JpaRepository<RotaryYear, UUID> {
    Optional<RotaryYear> findByPublicSlug(String publicSlug);
}