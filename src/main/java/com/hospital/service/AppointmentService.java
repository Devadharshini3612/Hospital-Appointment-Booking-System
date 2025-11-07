package com.hospital.service;

import com.hospital.model.Appointment;
import com.hospital.model.AppointmentStatus;
import com.hospital.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AppointmentService {
    
    @Autowired
    private AppointmentRepository appointmentRepository;
    
    @Autowired
    private EmailService emailService;
    
    public Appointment createAppointment(Appointment appointment) {
        // Validate appointment time
        if (appointment.getAppointmentDateTime().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Appointment date cannot be in the past");
        }
        
        // Ensure patient is properly saved
        if (appointment.getPatient().getId() == null) {
            throw new IllegalArgumentException("Patient must be saved before creating appointment");
        }
        
        // Check if doctor is available at the requested time
        int existingAppointments = appointmentRepository.countAppointmentsByDoctorAndDateTime(
            appointment.getDoctor().getId(), appointment.getAppointmentDateTime());
        
        if (existingAppointments > 0) {
            throw new IllegalArgumentException("Doctor is not available at the requested time");
        }
        
        // Set status to scheduled
        appointment.setStatus(AppointmentStatus.SCHEDULED);
        appointment.setCreatedAt(LocalDateTime.now());
        appointment.setUpdatedAt(LocalDateTime.now());
        
        Appointment savedAppointment = appointmentRepository.save(appointment);
        
        // Send confirmation email
        emailService.sendAppointmentConfirmation(savedAppointment);
        
        return savedAppointment;
    }
    
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }
    
    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepository.findById(id);
    }
    
    public List<Appointment> getAppointmentsByPatientId(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }
    
    public List<Appointment> getAppointmentsByDoctorId(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }
    
    public List<Appointment> getAppointmentsByStatus(AppointmentStatus status) {
        return appointmentRepository.findByStatus(status);
    }
    
    public Appointment updateAppointmentStatus(Long appointmentId, AppointmentStatus status) {
        Optional<Appointment> appointmentOpt = appointmentRepository.findById(appointmentId);
        
        if (appointmentOpt.isPresent()) {
            Appointment appointment = appointmentOpt.get();
            AppointmentStatus oldStatus = appointment.getStatus();
            appointment.setStatus(status);
            appointment.setUpdatedAt(LocalDateTime.now());
            
            Appointment updatedAppointment = appointmentRepository.save(appointment);
            
            // Send appropriate email based on status change
            if (status == AppointmentStatus.CANCELLED && oldStatus != AppointmentStatus.CANCELLED) {
                emailService.sendAppointmentCancellation(updatedAppointment);
            }
            
            return updatedAppointment;
        } else {
            throw new IllegalArgumentException("Appointment not found with id: " + appointmentId);
        }
    }
    
    public Appointment updateAppointment(Long appointmentId, Appointment appointmentDetails) {
        Optional<Appointment> appointmentOpt = appointmentRepository.findById(appointmentId);
        
        if (appointmentOpt.isPresent()) {
            Appointment appointment = appointmentOpt.get();
            
            // Update fields
            if (appointmentDetails.getAppointmentDateTime() != null) {
                appointment.setAppointmentDateTime(appointmentDetails.getAppointmentDateTime());
            }
            if (appointmentDetails.getReason() != null) {
                appointment.setReason(appointmentDetails.getReason());
            }
            if (appointmentDetails.getNotes() != null) {
                appointment.setNotes(appointmentDetails.getNotes());
            }
            
            appointment.setUpdatedAt(LocalDateTime.now());
            
            return appointmentRepository.save(appointment);
        } else {
            throw new IllegalArgumentException("Appointment not found with id: " + appointmentId);
        }
    }
    
    public void deleteAppointment(Long appointmentId) {
        Optional<Appointment> appointmentOpt = appointmentRepository.findById(appointmentId);
        
        if (appointmentOpt.isPresent()) {
            Appointment appointment = appointmentOpt.get();
            appointmentRepository.delete(appointment);
            
            // Send cancellation email
            emailService.sendAppointmentCancellation(appointment);
        } else {
            throw new IllegalArgumentException("Appointment not found with id: " + appointmentId);
        }
    }
    
    public List<Appointment> getUpcomingAppointments() {
        return appointmentRepository.findByDoctorAndDateTimeRange(
            null, LocalDateTime.now(), LocalDateTime.now().plusDays(30));
    }
    
    public boolean isDoctorAvailable(Long doctorId, LocalDateTime dateTime) {
        int existingAppointments = appointmentRepository.countAppointmentsByDoctorAndDateTime(doctorId, dateTime);
        return existingAppointments == 0;
    }
}
