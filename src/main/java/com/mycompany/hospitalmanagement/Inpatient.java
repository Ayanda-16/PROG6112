/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalmanagement;

/**
 *
 * @author anomp
 */
public class Inpatient extends Patient {
    private String wardNumber;
    private String bedNumber;
    
    /**
     * Constructor for Inpatient using super() to initialize inherited attributes.
     * @param patientId Unique identifier
     * @param firstName First name
     * @param lastName Last name
     * @param age Age
     * @param gender Gender
     * @param medicalCondition Medical condition
     * @param wardNumber Ward where patient is assigned
     * @param bedNumber Bed number in the ward
     */
    public Inpatient(String patientId, String firstName, String lastName, int age, 
                     String gender, String medicalCondition, String wardNumber, String bedNumber) {
        // Call parent constructor with INPATIENT category
        super(patientId, firstName, lastName, age, gender, medicalCondition, PatientCategory.INPATIENT);
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }
    
    /**
     * Overrides the displayDetails() method to include ward and bed information.
     */
    @Override
    public void displayDetails() {
        // Call parent's displayDetails to show common attributes
        super.displayDetails();
        // Add inpatient-specific information
        System.out.println("Ward Number: " + wardNumber);
        System.out.println("Bed Number: " + bedNumber);
    }
    
    // Getters and Setters for inpatient-specific attributes
    public String getWardNumber() { return wardNumber; }
    public void setWardNumber(String wardNumber) { this.wardNumber = wardNumber; }
    
    public String getBedNumber() { return bedNumber; }
    public void setBedNumber(String bedNumber) { this.bedNumber = bedNumber; }
}
