package com.assessment.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Doctor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	private LocalDateTime startTime;
	private LocalDateTime endTime;

	public String getAvailableHours() {
		if (startTime != null && endTime != null) {
			return startTime.toLocalTime() + " - " + endTime.toLocalTime();
		} else {
			return "Working hours not set";
		}

	}
}