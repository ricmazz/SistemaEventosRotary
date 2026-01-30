package br.com.rotary.sistemaeventos.core.repository;

import br.com.rotary.sistemaeventos.core.domain.RoleOption;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RoleOptionRepository extends JpaRepository<RoleOption, UUID> {

    List<RoleOption> findByIsActiveTrueOrderByNameAsc();

    Optional<RoleOption> findByNameIgnoreCase(String name);
}