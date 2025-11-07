package com.hospital.config;

import com.hospital.model.Doctor;
import com.hospital.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private DoctorRepository doctorRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Initialize sample doctors if none exist
        if (doctorRepository.count() == 0) {
            initializeDoctors();
        }
    }
    
    private void initializeDoctors() {
        Doctor doctor1 = new Doctor();
        doctor1.setFirstName("John");
        doctor1.setLastName("Smith");
        doctor1.setSpecialization("Cardiology");
        doctor1.setQualification("MD, Cardiology");
        doctor1.setExperienceYears(10);
        doctor1.setConsultationFee(150.0);
        doctor1.setAvailableDays("MON,TUE,WED,THU,FRI");
        doctor1.setAvailableTimeSlot("09:00-17:00");
        doctorRepository.save(doctor1);
        
        Doctor doctor2 = new Doctor();
        doctor2.setFirstName("Sarah");
        doctor2.setLastName("Johnson");
        doctor2.setSpecialization("Dermatology");
        doctor2.setQualification("MD, Dermatology");
        doctor2.setExperienceYears(8);
        doctor2.setConsultationFee(120.0);
        doctor2.setAvailableDays("MON,TUE,WED,THU");
        doctor2.setAvailableTimeSlot("10:00-16:00");
        doctorRepository.save(doctor2);
        
        Doctor doctor3 = new Doctor();
        doctor3.setFirstName("Michael");
        doctor3.setLastName("Brown");
        doctor3.setSpecialization("Pediatrics");
        doctor3.setQualification("MD, Pediatrics");
        doctor3.setExperienceYears(12);
        doctor3.setConsultationFee(100.0);
        doctor3.setAvailableDays("MON,TUE,WED,THU,FRI,SAT");
        doctor3.setAvailableTimeSlot("08:00-18:00");
        doctorRepository.save(doctor3);
        
        Doctor doctor4 = new Doctor();
        doctor4.setFirstName("Emily");
        doctor4.setLastName("Davis");
        doctor4.setSpecialization("Orthopedics");
        doctor4.setQualification("MD, Orthopedic Surgery");
        doctor4.setExperienceYears(15);
        doctor4.setConsultationFee(180.0);
        doctor4.setAvailableDays("MON,WED,FRI");
        doctor4.setAvailableTimeSlot("09:00-17:00");
        doctorRepository.save(doctor4);
        
        Doctor doctor5 = new Doctor();
        doctor5.setFirstName("David");
        doctor5.setLastName("Wilson");
        doctor5.setSpecialization("Neurology");
        doctor5.setQualification("MD, Neurology");
        doctor5.setExperienceYears(20);
        doctor5.setConsultationFee(200.0);
        doctor5.setAvailableDays("TUE,THU,SAT");
        doctor5.setAvailableTimeSlot("10:00-16:00");
        doctorRepository.save(doctor5);
        
        Doctor doctor6 = new Doctor();
        doctor6.setFirstName("Lisa");
        doctor6.setLastName("Anderson");
        doctor6.setSpecialization("Gynecology");
        doctor6.setQualification("MD, Gynecology");
        doctor6.setExperienceYears(14);
        doctor6.setConsultationFee(160.0);
        doctor6.setAvailableDays("MON,TUE,WED,THU,FRI");
        doctor6.setAvailableTimeSlot("09:00-17:00");
        doctorRepository.save(doctor6);
        
        System.out.println("Sample doctors initialized successfully!");
    }
}







