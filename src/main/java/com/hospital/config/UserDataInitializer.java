package com.hospital.config;

import com.hospital.model.User;
import com.hospital.model.UserRole;
import com.hospital.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserDataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Check if users already exist
        if (userRepository.count() == 0) {
            createTestUsers();
        }
    }
    
    private void createTestUsers() {
        // Create test patient
        User patient = new User();
        patient.setUsername("patient1");
        patient.setEmail("patient@hospital.com");
        patient.setPassword(passwordEncoder.encode("password123"));
        patient.setFirstName("John");
        patient.setLastName("Doe");
        patient.setPhoneNumber("123-456-7890");
        patient.setRole(UserRole.PATIENT);
        patient.setIsActive(true);
        userRepository.save(patient);
        
        // Create test doctor
        User doctor = new User();
        doctor.setUsername("doctor1");
        doctor.setEmail("doctor@hospital.com");
        doctor.setPassword(passwordEncoder.encode("password123"));
        doctor.setFirstName("Dr. Jane");
        doctor.setLastName("Smith");
        doctor.setPhoneNumber("987-654-3210");
        doctor.setRole(UserRole.DOCTOR);
        doctor.setIsActive(true);
        userRepository.save(doctor);
        
        // Create test admin
        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@hospital.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setFirstName("Admin");
        admin.setLastName("User");
        admin.setPhoneNumber("555-123-4567");
        admin.setRole(UserRole.ADMIN);
        admin.setIsActive(true);
        userRepository.save(admin);
        
        System.out.println("Test users created successfully!");
        System.out.println("Patient: patient1 / password123");
        System.out.println("Doctor: doctor1 / password123");
        System.out.println("Admin: admin / admin123");
    }
}











