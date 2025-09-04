package com.code.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.code.exception.ResourceNotFoundException;
import com.code.model.Patient;
import com.code.repository.PatientRepository;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepo;

    public List<Patient> getAllPatients(String name, int page, int size) {
        if (name != null && !name.trim().isEmpty()) {
            return getPatientsByName(name, page, size).getContent();
        } else {
            return patientRepo.findAll();
        }
    }

    public Page<Patient> getPatientsByName(String name, int page, int size) {
        return patientRepo.findByFullNameContainingIgnoreCase(name, PageRequest.of(page, size));
    }

    public Optional<Patient> getPatientById(long id) {
        return patientRepo.findById(id);
    }

    public Patient createPatient(Patient patient) {
        return patientRepo.save(patient);
    }

    public ResponseEntity<Patient> updatePatient(long patientId, Patient newPatient)
            throws ResourceNotFoundException {
        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + patientId));

        patient.setFullName(newPatient.getFullName());
        patient.setEmail(newPatient.getEmail());
        patient.setDob(newPatient.getDob());
        patient.setPhone(newPatient.getPhone());

        patientRepo.save(patient);
        return ResponseEntity.ok(patient);
    }

    /** 
     * Patch update: update only non-null fields
     */
    public ResponseEntity<Patient> patchUpdatePatient(long patientId, Patient patchPatient)
            throws ResourceNotFoundException {
        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + patientId));

        if (patchPatient.getFullName() != null) {
            patient.setFullName(patchPatient.getFullName());
        }
        if (patchPatient.getEmail() != null) {
            patient.setEmail(patchPatient.getEmail());
        }
        if (patchPatient.getDob() != null) {
            patient.setDob(patchPatient.getDob());
        }
        if (patchPatient.getPhone() != null) {
            patient.setPhone(patchPatient.getPhone());
        }

        patientRepo.save(patient);
        return ResponseEntity.ok(patient);
    }

    public ResponseEntity<Patient> deletePatient(long patientId) throws ResourceNotFoundException {
        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + patientId));
        patientRepo.deleteById(patientId);
        return ResponseEntity.ok(patient);
    }
}
