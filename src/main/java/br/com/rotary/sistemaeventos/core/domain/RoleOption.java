package br.com.rotary.sistemaeventos.core.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "role_option")
public class RoleOption {

    @Id
    @Column(columnDefinition = "uuid")
    @GeneratedValue
    private UUID id;

    @Column(nullable = false, length = 80)
    private String name;

    @Column(nullable = false)
    private boolean isActive;

    @ManyToOne(optional = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "rotary_year_id")
    private RotaryYear rotaryYear;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;
    
    public RoleOption() {
    	
    }

	public RoleOption(UUID id, String name, boolean isActive, RotaryYear rotaryYear, Instant createdAt,
			Instant updatedAt) {
		super();
		this.id = id;
		this.name = name;
		this.isActive = isActive;
		this.rotaryYear = rotaryYear;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public RotaryYear getRotaryYear() {
		return rotaryYear;
	}

	public void setRotaryYear(RotaryYear rotaryYear) {
		this.rotaryYear = rotaryYear;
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
		RoleOption other = (RoleOption) obj;
		return Objects.equals(id, other.id);
	}
}