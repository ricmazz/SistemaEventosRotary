package br.com.rotary.sistemaeventos.core.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "rotary_year")
public class RotaryYear {

    @Id
    @Column(columnDefinition = "uuid")
    @GeneratedValue
    private UUID id;

    @Column(nullable = false, unique = true, length = 7)
    private String code; // "2025-26"

    private LocalDate startsAt;
    private LocalDate endsAt;

    @Column(nullable = false)
    private boolean isCurrent;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;
    
    public RotaryYear() {
    	
    }

	public RotaryYear(UUID id, String code, LocalDate startsAt, LocalDate endsAt, boolean isCurrent, Instant createdAt,
			Instant updatedAt) {
		super();
		this.id = id;
		this.code = code;
		this.startsAt = startsAt;
		this.endsAt = endsAt;
		this.isCurrent = isCurrent;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public LocalDate getStartsAt() {
		return startsAt;
	}

	public void setStartsAt(LocalDate startsAt) {
		this.startsAt = startsAt;
	}

	public LocalDate getEndsAt() {
		return endsAt;
	}

	public void setEndsAt(LocalDate endsAt) {
		this.endsAt = endsAt;
	}

	public boolean isCurrent() {
		return isCurrent;
	}

	public void setCurrent(boolean isCurrent) {
		this.isCurrent = isCurrent;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}

	public Instant getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Instant updatedAt) {
		this.updatedAt = updatedAt;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RotaryYear other = (RotaryYear) obj;
		return Objects.equals(id, other.id);
	}
}