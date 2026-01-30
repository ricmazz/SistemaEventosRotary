package br.com.rotary.sistemaeventos.core.repository;

import br.com.rotary.sistemaeventos.core.domain.Club;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ClubRepository extends JpaRepository<Club, UUID> {
}