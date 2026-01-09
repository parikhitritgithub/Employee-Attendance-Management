package com.example.attendance.model;
import jakarta.persistence.*;

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // database will auto-generate the ID
    //IDENTITY → database uses auto-increment
    private Long id ; // primary key 

    private String name ; 
    private String department ;
    public Employee() {

    }
    public Long getId() {
        return id ; 
    }
    public String getName() {
        return name ; 
    }
    public String getDepartment() {
        return department ; 
    }

    public void setName(String name) {
        this.name =name ; 
    }
    public void setDepartment(String department) {
        this.department = department ; 
    }

    
}
