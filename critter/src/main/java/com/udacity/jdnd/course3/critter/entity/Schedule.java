package com.udacity.jdnd.course3.critter.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Set;
import com.udacity.jdnd.course3.critter.user.EmployeeSkill; // Add this import

@Entity
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private LocalDate date;
    
    @ElementCollection(fetch = FetchType.EAGER)
    private Set<EmployeeSkill> activities;
    
    @ManyToMany
    private Set<Employee> employees;
    
    @ManyToMany
    private Set<Pet> pets;
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    
    public Set<EmployeeSkill> getActivities() { return activities; }
    public void setActivities(Set<EmployeeSkill> activities) { this.activities = activities; }
    
    public Set<Employee> getEmployees() { return employees; }
    public void setEmployees(Set<Employee> employees) { this.employees = employees; }
    
    public Set<Pet> getPets() { return pets; }
    public void setPets(Set<Pet> pets) { this.pets = pets; }
}