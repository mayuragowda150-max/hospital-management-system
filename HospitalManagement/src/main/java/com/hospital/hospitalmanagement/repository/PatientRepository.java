package com.hospital.hospitalmanagement.repository;

import com.hospital.hospitalmanagement.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Integer> {

    List<Patient> findByAdmissionDateBetween(LocalDate startDate, LocalDate endDate);

    List<Patient> findByAilmentContainingIgnoreCase(String ailment);

    List<Patient> findByAssignedDoctorIgnoreCase(String doctorName);
}
