package br.com.rotary.sistemaeventos.core.repository;

import br.com.rotary.sistemaeventos.core.domain.Enrollment;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface EnrollmentRepository extends JpaRepository<Enrollment, UUID> {
	List<Enrollment> findByCoursePublicSlug(String publicSlug);
	List<Enrollment> findByCourseId(UUID courseId);
}