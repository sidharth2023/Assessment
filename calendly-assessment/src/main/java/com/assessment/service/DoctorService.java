package com.assessment.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.assessment.exception.ResourceNotFoundException;
import com.assessment.model.Doctor;
import com.assessment.repository.DoctorRepository;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }
    
    public Doctor save(Doctor doctor) {
        return doctorRepository.save(doctor);
    }


    
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    
    public Doctor getDoctorById(Long doctorId) {
        return doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor not found with ID: " + doctorId));
    }

    
    public String getDoctorWorkingHours(Long doctorId) {
        Doctor doctor = getDoctorById(doctorId);
        return doctor.getAvailableHours(); 
    }

    
    public void validateDoctor(Long doctorId) {
        if (!doctorRepository.existsById(doctorId)) {
            throw new ResourceNotFoundException("Doctor not found with ID: " + doctorId);
        }
    }
}