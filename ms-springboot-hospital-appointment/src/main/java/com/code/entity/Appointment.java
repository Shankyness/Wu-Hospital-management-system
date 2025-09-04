
package com.code.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name="appointment")
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private Long doctorId;
    @Column(nullable = false)
    private Long patientId;
    @Column(nullable = false)
    private OffsetDateTime starts;
    @Column(nullable = false)
    private OffsetDateTime ends;
    @Column(nullable = false)
    private String status;
    @Column(nullable = false)
    private String notes;

    public Appointment() {
		super();
		// TODO Auto-generated constructor stub
	}
    
	public Appointment(Long id, Long doctorId, Long patientId, OffsetDateTime starts, OffsetDateTime ends,
			String status, String notes) {
		super();
		this.id = id;
		this.doctorId = doctorId;
		this.patientId = patientId;
		this.starts = starts;
		this.ends = ends;
		this.status = status;
		this.notes = notes;
	}

	// Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public OffsetDateTime getStart() { return starts; }
    public void setStart(OffsetDateTime start) { this.starts = start; }
    public OffsetDateTime getEnd() { return ends; }
    public void setEnd(OffsetDateTime end) { this.ends = end; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
