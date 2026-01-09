package com.example.attendance.service;

import com.example.attendance.model.Attendance;
import com.example.attendance.model.AttendanceStatus;
import com.example.attendance.model.Employee;
import com.example.attendance.exception.AttendanceAlreadyMarkedException;
import com.example.attendance.repository.AttendanceRepository;
import com.example.attendance.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    public Attendance markAttendance(Long employeeId, AttendanceStatus status) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        LocalDate today = LocalDate.now();

        attendanceRepository.findByEmployeeIdAndDate(employeeId, today)
                .ifPresent(a -> {
                    throw new AttendanceAlreadyMarkedException("Attendance already marked for today");
                });

        Attendance attendance = new Attendance();
        attendance.setEmployee(employee);
        attendance.setDate(today);
        attendance.setStatus(status);

        return attendanceRepository.save(attendance);
    }
    // monthly report 
    public long getMonthlyPresentCount(Long employeeId, int month , int year ) {
        LocalDate startDate= LocalDate.of(year, month,1);
         LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());

    return attendanceRepository.countByEmployeeIdAndStatusAndDateBetween(
            employeeId,
            AttendanceStatus.PRESENT,
            startDate,
            endDate
    );
    }
}
