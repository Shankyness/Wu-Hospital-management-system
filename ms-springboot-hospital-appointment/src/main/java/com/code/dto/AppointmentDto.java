
package com.code.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Size;
import java.time.OffsetDateTime;

public class AppointmentDto {

    @NotNull
    private Long doctorId;

    @NotNull
    private Long patientId;

    @NotNull
    private OffsetDateTime start;

    @NotNull
    @Future
    private OffsetDateTime end;

    @Size(max = 500)
    private String notes;

    // Constructors
    public AppointmentDto() {}

    public AppointmentDto(Long doctorId, Long patientId, OffsetDateTime start, OffsetDateTime end, String notes) {
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.start = start;
        this.end = end;
        this.notes = notes;
    }

    // Getters and Setters
    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public OffsetDateTime getStart() {
        return start;
    }

    public void setStart(OffsetDateTime start) {
        this.start = start;
    }

    public OffsetDateTime getEnd() {
        return end;
    }

    public void setEnd(OffsetDateTime end) {
        this.end = end;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
