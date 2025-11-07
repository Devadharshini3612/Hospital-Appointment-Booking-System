package com.hospital.repository;

import com.hospital.model.Appointment;
import com.hospital.model.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    
    List<Appointment> findByPatientId(Long patientId);
    
    List<Appointment> findByDoctorId(Long doctorId);
    
    List<Appointment> findByStatus(AppointmentStatus status);
    
    @Query("SELECT a FROM Appointment a WHERE a.doctor.id = :doctorId AND a.appointmentDateTime BETWEEN :startDateTime AND :endDateTime")
    List<Appointment> findByDoctorAndDateTimeRange(@Param("doctorId") Long doctorId, 
                                                   @Param("startDateTime") LocalDateTime startDateTime, 
                                                   @Param("endDateTime") LocalDateTime endDateTime);
    
    @Query("SELECT COUNT(a) FROM Appointment a WHERE a.doctor.id = :doctorId AND a.appointmentDateTime = :dateTime AND a.status != 'CANCELLED'")
    int countAppointmentsByDoctorAndDateTime(@Param("doctorId") Long doctorId, @Param("dateTime") LocalDateTime dateTime);
}











