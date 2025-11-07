package com.hospital.service;

import com.hospital.model.Appointment;
import com.hospital.model.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

@Service
public class EmailService {
    
    @Autowired
    private JavaMailSender mailSender;
    
    @Value("${hospital.name}")
    private String hospitalName;
    
    @Value("${hospital.email}")
    private String hospitalEmail;
    
    public void sendAppointmentConfirmation(Appointment appointment) {
        Patient patient = appointment.getPatient();
        String subject = "Appointment Confirmation - " + hospitalName;
        
        String message = String.format(
            "Dear %s,\n\n" +
            "Your appointment has been successfully scheduled!\n\n" +
            "Appointment Details:\n" +
            "Doctor: Dr. %s (%s)\n" +
            "Date & Time: %s\n" +
            "Reason: %s\n" +
            "Appointment ID: %s\n\n" +
            "Please arrive 15 minutes before your scheduled time.\n\n" +
            "If you need to cancel or reschedule, please contact us at least 24 hours in advance.\n\n" +
            "Thank you for choosing %s!\n\n" +
            "Best regards,\n" +
            "Appointment Team\n" +
            "%s",
            patient.getFullName(),
            appointment.getDoctor().getFullName(),
            appointment.getDoctor().getSpecialization(),
            appointment.getAppointmentDateTime().format(DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy 'at' h:mm a")),
            appointment.getReason(),
            appointment.getId(),
            hospitalName,
            hospitalEmail
        );
        
        sendEmail(patient.getEmail(), subject, message);
    }
    
    public void sendAppointmentReminder(Appointment appointment) {
        Patient patient = appointment.getPatient();
        String subject = "Appointment Reminder - " + hospitalName;
        
        String message = String.format(
            "Dear %s,\n\n" +
            "This is a reminder for your upcoming appointment.\n\n" +
            "Appointment Details:\n" +
            "Doctor: Dr. %s (%s)\n" +
            "Date & Time: %s\n" +
            "Reason: %s\n" +
            "Appointment ID: %s\n\n" +
            "Please arrive 15 minutes before your scheduled time.\n\n" +
            "If you need to cancel or reschedule, please contact us immediately.\n\n" +
            "Thank you!\n\n" +
            "Best regards,\n" +
            "Appointment Team\n" +
            "%s",
            patient.getFullName(),
            appointment.getDoctor().getFullName(),
            appointment.getDoctor().getSpecialization(),
            appointment.getAppointmentDateTime().format(DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy 'at' h:mm a")),
            appointment.getReason(),
            appointment.getId(),
            hospitalEmail
        );
        
        sendEmail(patient.getEmail(), subject, message);
    }
    
    public void sendAppointmentCancellation(Appointment appointment) {
        Patient patient = appointment.getPatient();
        String subject = "Appointment Cancelled - " + hospitalName;
        
        String message = String.format(
            "Dear %s,\n\n" +
            "Your appointment has been cancelled.\n\n" +
            "Cancelled Appointment Details:\n" +
            "Doctor: Dr. %s (%s)\n" +
            "Date & Time: %s\n" +
            "Reason: %s\n" +
            "Appointment ID: %s\n\n" +
            "If you need to reschedule, please contact us to book a new appointment.\n\n" +
            "Thank you!\n\n" +
            "Best regards,\n" +
            "Appointment Team\n" +
            "%s",
            patient.getFullName(),
            appointment.getDoctor().getFullName(),
            appointment.getDoctor().getSpecialization(),
            appointment.getAppointmentDateTime().format(DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy 'at' h:mm a")),
            appointment.getReason(),
            appointment.getId(),
            hospitalEmail
        );
        
        sendEmail(patient.getEmail(), subject, message);
    }
    
    private void sendEmail(String to, String subject, String message) {
        try {
            SimpleMailMessage mailMessage = new SimpleMailMessage();
            mailMessage.setFrom(hospitalEmail);
            mailMessage.setTo(to);
            mailMessage.setSubject(subject);
            mailMessage.setText(message);
            
            mailSender.send(mailMessage);
            System.out.println("Email sent successfully to: " + to);
        } catch (Exception e) {
            System.err.println("Error sending email to " + to + ": " + e.getMessage());
        }
    }
}











