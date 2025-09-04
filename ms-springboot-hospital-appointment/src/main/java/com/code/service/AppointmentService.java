
package com.code.service;

import com.code.dto.AppointmentDto;
import com.code.entity.Appointment;
import com.code.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repository;

    public Appointment createAppointment(AppointmentDto dto) {
        Appointment appointment = new Appointment();
        appointment.setDoctorId(dto.getDoctorId());
        appointment.setPatientId(dto.getPatientId());
        appointment.setStart(dto.getStart());
        appointment.setEnd(dto.getEnd());
        appointment.setNotes(dto.getNotes());
        appointment.setStatus("BOOKED");
        return repository.save(appointment);
    }

    public Appointment getAppointment(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    public List<Appointment> searchAppointments(Long doctorId, Long patientId,OffsetDateTime starts) {
        return repository.findByDoctorIdAndPatientIdAndStarts(doctorId, patientId,starts);
    }

    public void cancelAppointment(Long id) {
        Appointment appointment = getAppointment(id);
        appointment.setStatus("CANCELLED");
        repository.save(appointment);
    }

    public Appointment completeAppointment(Long id) {
        Appointment appointment = getAppointment(id);
        appointment.setStatus("COMPLETED");
        return repository.save(appointment);
    }

    public Appointment rescheduleAppointment(Long id, AppointmentDto dto) {
        Appointment appointment = getAppointment(id);
        appointment.setStart(dto.getStart());
        appointment.setEnd(dto.getEnd());
        appointment.setNotes(dto.getNotes());
        appointment.setStatus("RESCHEDULED");
        return repository.save(appointment);
    }
}

