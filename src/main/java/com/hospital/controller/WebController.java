package com.hospital.controller;

import com.hospital.model.Appointment;
import com.hospital.model.Doctor;
import com.hospital.model.Patient;
import com.hospital.service.AppointmentService;
import com.hospital.service.PatientService;
import com.hospital.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;

@Controller
public class WebController {
    
    @Autowired
    private AppointmentService appointmentService;
    
    @Autowired
    private PatientService patientService;
    
    @Autowired
    private DoctorRepository doctorRepository;
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("hospitalName", "City General Hospital");
        return "index";
    }
    
    @GetMapping("/book")
    public String bookAppointment(Model model) {
        List<Doctor> doctors = doctorRepository.findAll();
        model.addAttribute("doctors", doctors);
        model.addAttribute("patient", new Patient());
        return "book-appointment";
    }
    
    @PostMapping("/book")
    public String submitAppointment(@Valid @ModelAttribute("patient") Patient patient,
                                  @RequestParam Long doctorId,
                                  @RequestParam String appointmentDate,
                                  @RequestParam String appointmentTime,
                                  @RequestParam String reason,
                                  @RequestParam(required = false) String notes,
                                  Model model) {
        try {
            // Find doctor
            Doctor doctor = doctorRepository.findById(doctorId)
                    .orElseThrow(() -> new IllegalArgumentException("Doctor not found"));
            
            // Parse date and time
            LocalDateTime appointmentDateTime = LocalDateTime.parse(appointmentDate + "T" + appointmentTime);
            
            // Create appointment
            Appointment appointment = new Appointment();
            appointment.setPatient(patient);
            appointment.setDoctor(doctor);
            appointment.setAppointmentDateTime(appointmentDateTime);
            appointment.setReason(reason);
            appointment.setNotes(notes);
            
            Appointment createdAppointment = appointmentService.createAppointment(appointment);
            
            model.addAttribute("appointment", createdAppointment);
            model.addAttribute("success", true);
            return "appointment-confirmation";
            
        } catch (Exception e) {
            List<Doctor> doctors = doctorRepository.findAll();
            model.addAttribute("doctors", doctors);
            model.addAttribute("patient", patient);
            model.addAttribute("error", "Failed to book appointment: " + e.getMessage());
            return "book-appointment";
        }
    }
    
    @GetMapping("/appointment-confirmation")
    public String appointmentConfirmation(@RequestParam Long id, Model model) {
        try {
            Appointment appointment = appointmentService.getAppointmentById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Appointment not found"));
            model.addAttribute("appointment", appointment);
            return "appointment-confirmation";
        } catch (Exception e) {
            model.addAttribute("error", "Appointment not found");
            return "redirect:/book";
        }
    }
    
    @GetMapping("/appointments")
    public String viewAppointments(Model model) {
        List<Appointment> appointments = appointmentService.getAllAppointments();
        model.addAttribute("appointments", appointments);
        return "appointments";
    }
    
    @GetMapping("/appointments/patient/{email}")
    public String viewPatientAppointments(@PathVariable String email, Model model) {
        Patient patient = patientService.getPatientByEmail(email).orElse(null);
        if (patient != null) {
            List<Appointment> appointments = appointmentService.getAppointmentsByPatientId(patient.getId());
            model.addAttribute("patient", patient);
            model.addAttribute("appointments", appointments);
        }
        return "patient-appointments";
    }
    
    @PostMapping("/appointments/{id}/cancel")
    public String cancelAppointment(@PathVariable Long id, Model model) {
        try {
            appointmentService.updateAppointmentStatus(id, com.hospital.model.AppointmentStatus.CANCELLED);
            return "redirect:/appointments";
        } catch (Exception e) {
            model.addAttribute("error", "Failed to cancel appointment: " + e.getMessage());
            return "redirect:/appointments";
        }
    }
}
