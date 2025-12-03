package com.assessment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assessment.model.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByDoctorId(Long doctorId);
}
