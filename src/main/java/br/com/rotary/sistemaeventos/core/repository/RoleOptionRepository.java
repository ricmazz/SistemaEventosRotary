package br.com.rotary.sistemaeventos.core.repository;

import br.com.rotary.sistemaeventos.core.domain.RoleOption;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RoleOptionRepository extends JpaRepository<RoleOption, UUID> {
    Optional<RoleOption> findByPublicSlug(String publicSlug);
}