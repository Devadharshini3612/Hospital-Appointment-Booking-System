package com.hospital.service;

import com.hospital.model.Patient;
import com.hospital.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PatientService {
    
    @Autowired
    private PatientRepository patientRepository;
    
    public Patient createPatient(Patient patient) {
        // Check if patient with email already exists
        if (patientRepository.existsByEmail(patient.getEmail())) {
            throw new IllegalArgumentException("Patient with email " + patient.getEmail() + " already exists");
        }
        
        return patientRepository.save(patient);
    }
    
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
    
    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }
    
    public Optional<Patient> getPatientByEmail(String email) {
        return patientRepository.findByEmail(email);
    }
    
    public Patient updatePatient(Long patientId, Patient patientDetails) {
        Optional<Patient> patientOpt = patientRepository.findById(patientId);
        
        if (patientOpt.isPresent()) {
            Patient patient = patientOpt.get();
            
            // Update fields
            if (patientDetails.getFirstName() != null) {
                patient.setFirstName(patientDetails.getFirstName());
            }
            if (patientDetails.getLastName() != null) {
                patient.setLastName(patientDetails.getLastName());
            }
            if (patientDetails.getEmail() != null) {
                patient.setEmail(patientDetails.getEmail());
            }
            if (patientDetails.getPhoneNumber() != null) {
                patient.setPhoneNumber(patientDetails.getPhoneNumber());
            }
            if (patientDetails.getDateOfBirth() != null) {
                patient.setDateOfBirth(patientDetails.getDateOfBirth());
            }
            if (patientDetails.getAddress() != null) {
                patient.setAddress(patientDetails.getAddress());
            }
            
            return patientRepository.save(patient);
        } else {
            throw new IllegalArgumentException("Patient not found with id: " + patientId);
        }
    }
    
    public void deletePatient(Long patientId) {
        Optional<Patient> patientOpt = patientRepository.findById(patientId);
        
        if (patientOpt.isPresent()) {
            patientRepository.delete(patientOpt.get());
        } else {
            throw new IllegalArgumentException("Patient not found with id: " + patientId);
        }
    }
    
    public Patient findOrCreatePatient(Patient patientData) {
        try {
            System.out.println("Received patient data:");
            System.out.println("  First Name: " + patientData.getFirstName());
            System.out.println("  Last Name: " + patientData.getLastName());
            System.out.println("  Email: " + patientData.getEmail());
            System.out.println("  Phone Number: " + patientData.getPhoneNumber());
            System.out.println("  Date of Birth: " + patientData.getDateOfBirth());
            System.out.println("  Address: " + patientData.getAddress());
            
            Optional<Patient> existingPatient = patientRepository.findByEmail(patientData.getEmail());
            
            if (existingPatient.isPresent()) {
                System.out.println("Found existing patient with ID: " + existingPatient.get().getId());
                return existingPatient.get();
            } else {
                // Validate required fields before creating
                if (patientData.getFirstName() == null || patientData.getFirstName().trim().isEmpty()) {
                    throw new IllegalArgumentException("First name is required");
                }
                if (patientData.getLastName() == null || patientData.getLastName().trim().isEmpty()) {
                    throw new IllegalArgumentException("Last name is required");
                }
                if (patientData.getEmail() == null || patientData.getEmail().trim().isEmpty()) {
                    throw new IllegalArgumentException("Email is required");
                }
                if (patientData.getPhoneNumber() == null || patientData.getPhoneNumber().trim().isEmpty()) {
                    throw new IllegalArgumentException("Phone number is required");
                }
                
                // Create and save the new patient
                Patient newPatient = createPatient(patientData);
                
                // Ensure the patient is properly saved and has an ID
                if (newPatient.getId() == null) {
                    throw new RuntimeException("Failed to save patient - patient ID is null after save");
                }
                
                System.out.println("Patient created successfully with ID: " + newPatient.getId());
                return newPatient;
            }
        } catch (Exception e) {
            System.err.println("Error in findOrCreatePatient: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}
