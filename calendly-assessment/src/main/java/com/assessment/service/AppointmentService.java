package com.assessment.service;

import com.assessment.dto.AppointmentRequestDTO;
import com.assessment.dto.TimeSlotDTO;
import com.assessment.enums.AppointmentType;
import com.assessment.exception.ResourceNotFoundException;
import com.assessment.model.Appointment;
import com.assessment.model.Doctor;
import com.assessment.repository.AppointmentRepository;
import com.assessment.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppointmentService {

    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    public AppointmentService(DoctorRepository doctorRepository,
                              AppointmentRepository appointmentRepository) {
        this.doctorRepository = doctorRepository;
        this.appointmentRepository = appointmentRepository;
    }

    public List<TimeSlotDTO> getAvailableSlots(Long doctorId, AppointmentType type) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        int duration = type.getDurationMinutes();
        LocalDateTime start = doctor.getStartTime();
        LocalDateTime end = doctor.getEndTime();

        List<Appointment> existingAppointments = appointmentRepository.findByDoctorId(doctorId);
        List<TimeSlotDTO> availableSlots = new ArrayList<>();

        LocalDateTime slotStart = start;

        while (!slotStart.plusMinutes(duration).isAfter(end)) {
            LocalDateTime slotEnd = slotStart.plusMinutes(duration);

            LocalDateTime slotStartFinal = slotStart;
            LocalDateTime slotEndFinal = slotEnd;

            boolean conflict = existingAppointments.stream()
                    .anyMatch(a ->
                            slotStartFinal.isBefore(a.getEndTime()) &&
                                    slotEndFinal.isAfter(a.getStartTime())
                    );

            if (!conflict) {
                availableSlots.add(new TimeSlotDTO(slotStart, slotEnd));
            }

            slotStart = slotStart.plusMinutes(15); 
        }

        return availableSlots;
    }

    public Appointment createAppointment(AppointmentRequestDTO dto) {

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        List<Appointment> overlapping = appointmentRepository.findByDoctorId(dto.getDoctorId()).stream()
                .filter(a -> dto.getStartTime().isBefore(a.getEndTime()) &&
                        dto.getStartTime().plusMinutes(dto.getType().getDurationMinutes()).isAfter(a.getStartTime()))
                .collect(Collectors.toList());

        if (!overlapping.isEmpty()) {
            throw new IllegalArgumentException("Requested slot overlaps with existing appointment");
        }

        Appointment appointment = new Appointment();
        appointment.setDoctor(doctor);
        appointment.setPatientName(dto.getPatientName());
        appointment.setStartTime(dto.getStartTime());
        appointment.setEndTime(dto.getStartTime().plusMinutes(dto.getType().getDurationMinutes()));
        appointment.setType(dto.getType());

        return appointmentRepository.save(appointment);
    }
    
    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));
    }

    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }

}
