package com.assessment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assessment.model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
