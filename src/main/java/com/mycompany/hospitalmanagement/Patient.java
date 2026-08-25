/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalmanagement;

/**
 *
 * @author anomp
 */
public class Patient {

    // Core patient attributes
    private String patientId;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String medicalCondition;
    private PatientCategory category;
    
    /**
     * Constructor to create a new Patient object.
     * @param patientId Unique identifier for the patient
     * @param firstName Patient's first name
     * @param lastName Patient's last name
     * @param age Patient's age
     * @param gender Patient's gender
     * @param medicalCondition Patient's medical condition
     * @param category Patient category (INPATIENT, OUTPATIENT, EMERGENCY)
     */
    public Patient(String patientId, String firstName, String lastName, int age, 
                   String gender, String medicalCondition, PatientCategory category) {
        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.medicalCondition = medicalCondition;
        this.category = category;
    }
    
    /**
     * Displays patient details in a formatted output.
     * Can be overridden by subclasses to include additional information.
     */
    public void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Medical Condition: " + medicalCondition);
        System.out.println("Category: " + category.getDisplayName());
    }
    
    // Getters and Setters
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    
    public String getMedicalCondition() { return medicalCondition; }
    public void setMedicalCondition(String medicalCondition) { this.medicalCondition = medicalCondition; }
    
    public PatientCategory getCategory() { return category; }
    public void setCategory(PatientCategory category) { this.category = category; }
    
    /**
     * Returns the full name of the patient.
     * @return First name + Last name
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }
}
