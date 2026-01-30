package br.com.rotary.sistemaeventos.core.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

import br.com.rotary.sistemaeventos.core.domain.RotaryYear;

public interface RotaryYearRepository extends JpaRepository<RotaryYear, UUID> {

    Optional<RotaryYear> findByIsCurrentTrue();

    Optional<RotaryYear> findByCode(String code);
}