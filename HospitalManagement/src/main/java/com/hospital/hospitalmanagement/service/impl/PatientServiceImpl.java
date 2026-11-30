package com.hospital.hospitalmanagement.service.impl;

import com.hospital.hospitalmanagement.dto.PatientDTO;
import com.hospital.hospitalmanagement.entity.Patient;
import com.hospital.hospitalmanagement.exception.ResourceNotFoundException;
import com.hospital.hospitalmanagement.repository.PatientRepository;
import com.hospital.hospitalmanagement.service.PatientService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public PatientDTO addPatient(PatientDTO dto) {
        Patient patient = toEntity(dto);
        patient.setPatientId(null);
        return toDTO(patientRepository.save(patient));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PatientDTO> getAllPatients() {
        return patientRepository.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PatientDTO getPatientById(Integer patientId) {
        return toDTO(findPatient(patientId));
    }

    @Override
    public PatientDTO updatePatient(Integer patientId, PatientDTO dto) {
        Patient patient = findPatient(patientId);
        patient.setPatientName(dto.getPatientName().trim());
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setAdmissionDate(dto.getAdmissionDate());
        patient.setAilment(dto.getAilment().trim());
        patient.setAssignedDoctor(dto.getAssignedDoctor().trim());
        return toDTO(patientRepository.save(patient));
    }

    @Override
    public void deletePatient(Integer patientId) {
        patientRepository.delete(findPatient(patientId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PatientDTO> getPatientsByAdmissionDate(LocalDate start, LocalDate end) {
        if (start == null || end == null || end.isBefore(start)) {
            throw new IllegalArgumentException("Provide valid start and end dates; end must not be before start");
        }
        return patientRepository.findByAdmissionDateBetween(start, end).stream().map(this::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PatientDTO> getPatientsByAilment(String ailment) {
        if (ailment == null || ailment.isBlank()) {
            throw new IllegalArgumentException("Ailment search text is required");
        }
        return patientRepository.findByAilmentContainingIgnoreCase(ailment.trim()).stream().map(this::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PatientDTO> getPatientsByDoctor(String doctor) {
        if (doctor == null || doctor.isBlank()) {
            throw new IllegalArgumentException("Doctor name is required");
        }
        return patientRepository.findByAssignedDoctorIgnoreCase(doctor.trim()).stream().map(this::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Long> getPatientCountsByDoctor() {
        return patientRepository.findAll().stream()
                .collect(Collectors.groupingBy(Patient::getAssignedDoctor, Collectors.counting()));
    }

    private Patient findPatient(Integer id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + id));
    }

    private Patient toEntity(PatientDTO dto) {
        Patient p = new Patient();
        p.setPatientName(dto.getPatientName().trim());
        p.setAge(dto.getAge());
        p.setGender(dto.getGender());
        p.setAdmissionDate(dto.getAdmissionDate());
        p.setAilment(dto.getAilment().trim());
        p.setAssignedDoctor(dto.getAssignedDoctor().trim());
        return p;
    }

    private PatientDTO toDTO(Patient p) {
        PatientDTO dto = new PatientDTO();
        dto.setPatientId(p.getPatientId());
        dto.setPatientName(p.getPatientName());
        dto.setAge(p.getAge());
        dto.setGender(p.getGender());
        dto.setAdmissionDate(p.getAdmissionDate());
        dto.setAilment(p.getAilment());
        dto.setAssignedDoctor(p.getAssignedDoctor());
        return dto;
    }
}
