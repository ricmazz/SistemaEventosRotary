package br.com.rotary.sistemaeventos.core.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "course")
public class Course {

	@Id
	@Column(columnDefinition = "uuid")
	@GeneratedValue
	private UUID id;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "rotary_year_id", nullable = false)
	private RotaryYear rotaryYear;

	@Column(nullable = false, length = 140)
	private String title;

	@Column(columnDefinition = "text")
	private String description;

	@Column(length = 140)
	private String location;

	private OffsetDateTime startAt;
	private OffsetDateTime endAt;

	@Column(nullable = false)
	private int priceCents;

	private Integer capacity;

	@Column(nullable = false, unique = true, length = 80)
	private String publicSlug;

	@Column(nullable = false)
	private boolean isPublished;

	@Column(length = 200)
	private String pixKey;

	@Column(columnDefinition = "text")
	private String pixPayload;

	@Column(nullable = false)
	private boolean whatsappEnabled;

	@Column(length = 30)
	private String whatsappNumber;

	@Column(nullable = false)
	private Instant createdAt;

	@Column(nullable = false)
	private Instant updatedAt;

	public Course() {

	}

	public Course(UUID id, RotaryYear rotaryYear, String title, String description, String location,
			OffsetDateTime startAt, OffsetDateTime endAt, int priceCents, Integer capacity, String publicSlug,
			boolean isPublished, String pixKey, String pixPayload, boolean whatsappEnabled, String whatsappNumber,
			Instant createdAt, Instant updatedAt) {
		super();
		this.id = id;
		this.rotaryYear = rotaryYear;
		this.title = title;
		this.description = description;
		this.location = location;
		this.startAt = startAt;
		this.endAt = endAt;
		this.priceCents = priceCents;
		this.capacity = capacity;
		this.publicSlug = publicSlug;
		this.isPublished = isPublished;
		this.pixKey = pixKey;
		this.pixPayload = pixPayload;
		this.whatsappEnabled = whatsappEnabled;
		this.whatsappNumber = whatsappNumber;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public RotaryYear getRotaryYear() {
		return rotaryYear;
	}

	public void setRotaryYear(RotaryYear rotaryYear) {
		this.rotaryYear = rotaryYear;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public OffsetDateTime getStartAt() {
		return startAt;
	}

	public void setStartAt(OffsetDateTime startAt) {
		this.startAt = startAt;
	}

	public OffsetDateTime getEndAt() {
		return endAt;
	}

	public void setEndAt(OffsetDateTime endAt) {
		this.endAt = endAt;
	}

	public int getPriceCents() {
		return priceCents;
	}

	public void setPriceCents(int priceCents) {
		this.priceCents = priceCents;
	}

	public Integer getCapacity() {
		return capacity;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}

	public String getPublicSlug() {
		return publicSlug;
	}

	public void setPublicSlug(String publicSlug) {
		this.publicSlug = publicSlug;
	}

	public boolean isPublished() {
		return isPublished;
	}

	public void setPublished(boolean isPublished) {
		this.isPublished = isPublished;
	}

	public String getPixKey() {
		return pixKey;
	}

	public void setPixKey(String pixKey) {
		this.pixKey = pixKey;
	}

	public String getPixPayload() {
		return pixPayload;
	}

	public void setPixPayload(String pixPayload) {
		this.pixPayload = pixPayload;
	}

	public boolean isWhatsappEnabled() {
		return whatsappEnabled;
	}

	public void setWhatsappEnabled(boolean whatsappEnabled) {
		this.whatsappEnabled = whatsappEnabled;
	}

	public String getWhatsappNumber() {
		return whatsappNumber;
	}

	public void setWhatsappNumber(String whatsappNumber) {
		this.whatsappNumber = whatsappNumber;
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
		Course other = (Course) obj;
		return Objects.equals(id, other.id);
	}
}