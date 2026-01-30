package br.com.rotary.sistemaeventos.publicweb.controller;

import br.com.rotary.sistemaeventos.core.domain.Course;
import br.com.rotary.sistemaeventos.core.repository.CourseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import br.com.rotary.sistemaeventos.core.domain.*;
import br.com.rotary.sistemaeventos.core.repository.*;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Controller
@RequestMapping("/c")
public class CoursePublicController {

	private final CourseRepository courseRepository;
	private final RoleOptionRepository roleOptionRepository;
	private final ClubRepository clubRepository;
	private final EnrollmentRepository enrollmentRepository;

	public CoursePublicController(CourseRepository courseRepository, RoleOptionRepository roleOptionRepository,
			ClubRepository clubRepository, EnrollmentRepository enrollmentRepository) {
		this.courseRepository = courseRepository;
		this.roleOptionRepository = roleOptionRepository;
		this.clubRepository = clubRepository;
		this.enrollmentRepository = enrollmentRepository;
	}

	@GetMapping("/{slug}")
	public String coursePage(@PathVariable String slug, Model model) {
		Course course = courseRepository.findByPublicSlug(slug)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso não encontrado"));

		if (!course.isPublished()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso indisponível");
		}

		model.addAttribute("course", course);
		return "public/course";
	}

	@PostMapping("/{slug}/inscrever")
	@Transactional
	public String enroll(@PathVariable String slug, @RequestParam String fullName, @RequestParam String email,
			@RequestParam String phone, @RequestParam String district, @RequestParam UUID roleOptionId,
			@RequestParam(required = false) UUID clubId) {
		Course course = courseRepository.findByPublicSlug(slug)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso não encontrado"));

		// Carregar RoleOption e Club
		RoleOption roleOption = roleOptionRepository.findById(roleOptionId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cargo inválido"));

		Club club = null;
		if (clubId != null) {
			club = clubRepository.findById(clubId)
					.orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Clube inválido"));
		}

		Enrollment e = new Enrollment();
		e.setId(UUID.randomUUID()); // se você estiver usando @GeneratedValue, remova esta linha
		e.setCourse(course);
		e.setFullName(fullName);
		e.setEmail(email.toLowerCase().trim());
		e.setPhone(phone.trim());
		e.setDistrict(district.trim());
		e.setRoleOption(roleOption);
		e.setClub(club);
		if (club != null)
			e.setClubTypeSnapshot(club.getType());
		e.setPaymentStatus(PaymentStatus.PENDING);
		e.setAttendance(false);
		e.setCreatedAt(Instant.now());
		e.setUpdatedAt(Instant.now());

		enrollmentRepository.save(e);

		return "redirect:/c/" + slug + "/pagamento/" + e.getId();
	}

	@GetMapping("/{slug}/pagamento/{id}")
	public String paymentPage(@PathVariable String slug, @PathVariable UUID id, Model model) {
		Enrollment e = enrollmentRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Inscrição não encontrada"));

		if (!e.getCourse().getPublicSlug().equals(slug)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Inscrição não pertence a este curso");
		}

		model.addAttribute("enrollment", e);
		model.addAttribute("course", e.getCourse());
		return "public/payment";
	}
	
	@GetMapping("/{slug}/confirmacao/{id}")
	public String confirmation(@PathVariable String slug, @PathVariable UUID id, Model model) {
	    Enrollment e = enrollmentRepository.findById(id)
	            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Inscrição não encontrada"));

	    if (!e.getCourse().getPublicSlug().equals(slug)) {
	        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Inscrição não pertence a este curso");
	    }

	    model.addAttribute("enrollment", e);
	    model.addAttribute("course", e.getCourse());
	    return "public/confirmation";
	}
}