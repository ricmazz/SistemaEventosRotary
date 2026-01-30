package br.com.rotary.sistemaeventos.core.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "enrollment")
public class Enrollment {

    @Id
    @Column(columnDefinition = "uuid")
    @GeneratedValue
    private UUID id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @Column(nullable = false, length = 140)
    private String fullName;

    @Column(nullable = false, length = 140)
    private String email;

    @Column(nullable = false, length = 30)
    private String phone;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "club_id")
    private Club club;

    @Enumerated(EnumType.STRING)
    @Column(name = "club_type_snapshot", length = 20)
    private ClubType clubTypeSnapshot;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "role_option_id", nullable = false)
    private RoleOption roleOption;

    @Column(nullable = false, length = 30)
    private String district;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    @Column(nullable = false)
    private boolean attendance;

    private OffsetDateTime certificateSentAt;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;
    
    public Enrollment() {
    	
    }

	public Enrollment(UUID id, Course course, String fullName, String email, String phone, Club club,
			ClubType clubTypeSnapshot, RoleOption roleOption, String district, PaymentStatus paymentStatus,
			boolean attendance, OffsetDateTime certificateSentAt, Instant createdAt, Instant updatedAt) {
		super();
		this.id = id;
		this.course = course;
		this.fullName = fullName;
		this.email = email;
		this.phone = phone;
		this.club = club;
		this.clubTypeSnapshot = clubTypeSnapshot;
		this.roleOption = roleOption;
		this.district = district;
		this.paymentStatus = paymentStatus;
		this.attendance = attendance;
		this.certificateSentAt = certificateSentAt;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public Club getClub() {
		return club;
	}

	public void setClub(Club club) {
		this.club = club;
	}

	public ClubType getClubTypeSnapshot() {
		return clubTypeSnapshot;
	}

	public void setClubTypeSnapshot(ClubType clubTypeSnapshot) {
		this.clubTypeSnapshot = clubTypeSnapshot;
	}

	public RoleOption getRoleOption() {
		return roleOption;
	}

	public void setRoleOption(RoleOption roleOption) {
		this.roleOption = roleOption;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public PaymentStatus getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(PaymentStatus paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public boolean isAttendance() {
		return attendance;
	}

	public void setAttendance(boolean attendance) {
		this.attendance = attendance;
	}

	public OffsetDateTime getCertificateSentAt() {
		return certificateSentAt;
	}

	public void setCertificateSentAt(OffsetDateTime certificateSentAt) {
		this.certificateSentAt = certificateSentAt;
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
		Enrollment other = (Enrollment) obj;
		return Objects.equals(id, other.id);
	}
    
    
}