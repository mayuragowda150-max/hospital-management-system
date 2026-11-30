package com.hospital.hospitalmanagement.controller;

import com.hospital.hospitalmanagement.dto.PatientDTO;
import com.hospital.hospitalmanagement.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/patients")
@CrossOrigin(origins = "*")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public ResponseEntity<PatientDTO> addPatient(@Valid @RequestBody PatientDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(patientService.addPatient(dto));
    }

    @GetMapping
    public ResponseEntity<List<PatientDTO>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    @GetMapping("/{patientId}")
    public ResponseEntity<PatientDTO> getPatientById(@PathVariable Integer patientId) {
        return ResponseEntity.ok(patientService.getPatientById(patientId));
    }

    @PutMapping("/{patientId}")
    public ResponseEntity<PatientDTO> updatePatient(
            @PathVariable Integer patientId, @Valid @RequestBody PatientDTO dto) {
        return ResponseEntity.ok(patientService.updatePatient(patientId, dto));
    }

    @DeleteMapping("/{patientId}")
    public ResponseEntity<Void> deletePatient(@PathVariable Integer patientId) {
        patientService.deletePatient(patientId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/reports/admissions")
    public ResponseEntity<List<PatientDTO>> reportByAdmissionDates(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return ResponseEntity.ok(patientService.getPatientsByAdmissionDate(start, end));
    }

    @GetMapping("/reports/ailment")
    public ResponseEntity<List<PatientDTO>> reportByAilment(@RequestParam String ailment) {
        return ResponseEntity.ok(patientService.getPatientsByAilment(ailment));
    }

    @GetMapping("/reports/doctor")
    public ResponseEntity<List<PatientDTO>> reportByDoctor(@RequestParam String doctor) {
        return ResponseEntity.ok(patientService.getPatientsByDoctor(doctor));
    }

    @GetMapping("/reports/doctor-counts")
    public ResponseEntity<Map<String, Long>> reportDoctorCounts() {
        return ResponseEntity.ok(patientService.getPatientCountsByDoctor());
    }
}
