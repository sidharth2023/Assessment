package com.assessment.controller;

import com.assessment.dto.AppointmentRequestDTO;
import com.assessment.dto.TimeSlotDTO;
import com.assessment.enums.AppointmentType;
import com.assessment.model.Appointment;
import com.assessment.service.AppointmentService;

import jakarta.servlet.http.HttpServletRequest;

import com.assessment.exception.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // ---- FETCH AVAILABLE SLOTS ----
    @GetMapping("/slots")
    public List<TimeSlotDTO> getSlots(@RequestParam Long doctorId,
                                      @RequestParam AppointmentType type) {
        return appointmentService.getAvailableSlots(doctorId, type);
    }

    // ---- CREATE APPOINTMENT ----
    @PostMapping
    public ResponseEntity<?> book(@RequestBody AppointmentRequestDTO dto, HttpServletRequest request) {
        try {
            Appointment appointment = appointmentService.createAppointment(dto);
            return ResponseEntity.ok(appointment);
        } catch (IllegalArgumentException ex) {
            ApiError error = new ApiError(ex.getMessage(), request.getRequestURI());
            return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getById(@PathVariable Long id) {
        return ResponseEntity.ok(appointmentService.getAppointmentById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }

}
