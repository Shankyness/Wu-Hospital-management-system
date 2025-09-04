package com.code.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.code.exception.ResourceNotFoundException;
import com.code.model.Patient;
import com.code.service.PatientService;

@RestController
@RequestMapping("/papi")
public class PatientController {

	@Autowired
	private PatientService patientService;

	@GetMapping("/patients")
	public List<Patient> getPatientList(@RequestParam(required = false) String name,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
		return patientService.getAllPatients(name, page, size);
	}

	@GetMapping("/patients/{id}")
	public Patient getPatient(@PathVariable long id) throws ResourceNotFoundException {
		return patientService.getPatientById(id)
				.orElseThrow(() -> new ResourceNotFoundException("patient with id " + id + " does not exist."));
	}

	@PostMapping("/patients")
	public ResponseEntity<Patient> savePatient(@RequestBody Patient patient) {
		return ResponseEntity.ok(patientService.createPatient(patient));
	}

	@PutMapping("/patients/{id}")
	public ResponseEntity<Patient> updatePatient(@PathVariable long id, @RequestBody Patient newPatient)
			throws ResourceNotFoundException {
		return patientService.updatePatient(id, newPatient);
	}

	@PatchMapping("/patients/{id}")
	public ResponseEntity<Patient> patchUpdatePatient(@PathVariable long id, @RequestBody Patient newPatient)
			throws ResourceNotFoundException {
		return patientService.patchUpdatePatient(id, newPatient);
	}

	@DeleteMapping("/patients/{id}")
	public ResponseEntity<Patient> deletePatient(@PathVariable long id) throws ResourceNotFoundException {
		return patientService.deletePatient(id);
	}
}
