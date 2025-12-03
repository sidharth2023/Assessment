package com.assessment;

import org.springframework.stereotype.Component;

@Component
public class CalendlyClient {

    public String getDoctorCalendlyUrl(Long doctorId) {
        return "https://calendly.com/doctor-" + doctorId;
    }

    public String createCalendlyEvent(String doctorUrl, String patientName) {
        return "Event created for " + patientName + " at " + doctorUrl;
    }
}