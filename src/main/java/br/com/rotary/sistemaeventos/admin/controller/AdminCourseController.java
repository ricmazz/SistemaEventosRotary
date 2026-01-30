package br.com.rotary.sistemaeventos.admin.controller;

import br.com.rotary.sistemaeventos.core.domain.Course;
import br.com.rotary.sistemaeventos.core.domain.RotaryYear;
import br.com.rotary.sistemaeventos.core.repository.CourseRepository;
import br.com.rotary.sistemaeventos.core.repository.EnrollmentRepository;
import br.com.rotary.sistemaeventos.core.repository.RotaryYearRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.UUID;

@Controller
@RequestMapping("/admin/courses")
public class AdminCourseController {

    private final CourseRepository courseRepository;
    private final RotaryYearRepository rotaryYearRepository;
    private final EnrollmentRepository enrollmentRepository;

    public AdminCourseController(CourseRepository courseRepository, RotaryYearRepository rotaryYearRepository, EnrollmentRepository enrollmentRepository) {
        this.courseRepository = courseRepository;
        this.rotaryYearRepository = rotaryYearRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", courseRepository.findAll());
        return "admin/courses/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("course", new Course());
        return "admin/courses/form";
    }

    @PostMapping
    @Transactional
    public String create(@ModelAttribute Course course) {
        RotaryYear current = rotaryYearRepository.findByIsCurrentTrue()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ano rotário atual não configurado"));

        course.setRotaryYear(current);
        course.setCreatedAt(Instant.now());
        course.setUpdatedAt(Instant.now());

        courseRepository.save(course);
        return "redirect:/admin/courses";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable UUID id, Model model) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        model.addAttribute("course", course);
        return "admin/courses/form";
    }

    @PostMapping("/{id}")
    @Transactional
    public String update(@PathVariable UUID id, @ModelAttribute Course form) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        course.setTitle(form.getTitle());
        course.setDescription(form.getDescription());
        course.setLocation(form.getLocation());
        course.setStartAt(form.getStartAt());
        course.setEndAt(form.getEndAt());
        course.setPublicSlug(form.getPublicSlug());
        course.setPriceCents(form.getPriceCents());
        course.setPixKey(form.getPixKey());
        course.setPixPayload(form.getPixPayload());
        course.setWhatsappEnabled(form.isWhatsappEnabled());
        course.setWhatsappNumber(form.getWhatsappNumber());
        course.setPublished(form.isPublished());
        course.setUpdatedAt(Instant.now());

        courseRepository.save(course);
        return "redirect:/admin/courses";
    }
    
    @GetMapping("/{id}/enrollments")
    public String enrollments(@PathVariable UUID id, Model model) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        model.addAttribute("course", course);
        model.addAttribute("enrollments", enrollmentRepository.findByCourseId(id));
        return "admin/enrollments/list";
    }
}