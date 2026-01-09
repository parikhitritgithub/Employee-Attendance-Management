package com.example.attendance.controller;

import com.example.attendance.model.Attendance;
import com.example.attendance.model.AttendanceStatus;
import com.example.attendance.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping("/mark")
    public Attendance markAttendance(
            @RequestParam Long employeeId,
            @RequestParam AttendanceStatus status) {

        return attendanceService.markAttendance(employeeId, status);
    }
    
    @GetMapping("/monthly")
public long getMonthlyAttendance(
        @RequestParam Long employeeId,
        @RequestParam int month,
        @RequestParam int year) {

    return attendanceService.getMonthlyPresentCount(employeeId, month, year);
}
}
