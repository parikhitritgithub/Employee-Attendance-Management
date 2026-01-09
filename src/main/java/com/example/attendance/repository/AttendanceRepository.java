package com.example.attendance.repository;

import com.example.attendance.model.Attendance;
import com.example.attendance.model.AttendanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    Optional<Attendance> findByEmployeeIdAndDate(Long employeeId, LocalDate date);
    long countByEmployeeIdAndStatusAndDateBetween(
            Long employeeId,
            AttendanceStatus status,
            LocalDate startDate,
            LocalDate endDate
    ) ; 
}
