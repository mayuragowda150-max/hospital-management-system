package com.hospital.hospitalmanagement.service;

import com.hospital.hospitalmanagement.dto.PatientDTO;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface PatientService {
    PatientDTO addPatient(PatientDTO patientDTO);
    List<PatientDTO> getAllPatients();
    PatientDTO getPatientById(Integer patientId);
    PatientDTO updatePatient(Integer patientId, PatientDTO patientDTO);
    void deletePatient(Integer patientId);
    List<PatientDTO> getPatientsByAdmissionDate(LocalDate start, LocalDate end);
    List<PatientDTO> getPatientsByAilment(String ailment);
    List<PatientDTO> getPatientsByDoctor(String doctor);
    Map<String, Long> getPatientCountsByDoctor();
}
