package com.example.attendance.model;
import com.example.attendance.model.AttendanceStatus;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    // private String status; // PRESENT / ABSENT 
    // instead of this we use enum 
    @Enumerated(EnumType.STRING)
    private AttendanceStatus status ; 

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    public Attendance() {}

    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public AttendanceStatus getStatus() {
        return status;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setStatus(AttendanceStatus status) {
        this.status = status;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}
