package com.code.controller;

import com.code.dto.AppointmentDto;
import com.code.entity.Appointment;
import com.code.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/aapi/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    @PostMapping
    public ResponseEntity<Appointment> create(@Valid @RequestBody AppointmentDto dto) {
        return ResponseEntity.ok(service.createAppointment(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Appointment> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getAppointment(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Appointment>> search(
            @RequestParam(required = false) Long doctorId,
            @RequestParam(required = false) Long patientId,
            @RequestParam(required=false) OffsetDateTime start
    ) {
        return ResponseEntity.ok(service.searchAppointments(doctorId, patientId,start));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(@PathVariable Long id) {
        service.cancelAppointment(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}:complete")
    public ResponseEntity<Appointment> complete(@PathVariable Long id) {
        return ResponseEntity.ok(service.completeAppointment(id));
    }

    @PostMapping("/{id}:reschedule")
    public ResponseEntity<Appointment> reschedule(@PathVariable Long id, @Valid @RequestBody AppointmentDto dto) {
        return ResponseEntity.ok(service.rescheduleAppointment(id, dto));
    }
}
