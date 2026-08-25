/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalmanagement;
import java.util.*;
/**
 *
 * @author anomp
 */
public class PatientService {
  
    // In-memory storage for patients (patientId -> Patient)
    private Map<String, Patient> patients;
    
    public PatientService() {
        this.patients = new HashMap<>();
    }
    
    /**
     * Registers a new patient in the system.
     * @param patient Patient object to register
     * @return true if registration successful, false if patient ID already exists
     */
    public boolean registerPatient(Patient patient) {
        // Check if patient ID already exists
        if (patients.containsKey(patient.getPatientId())) {
            System.out.println("Error: Patient ID " + patient.getPatientId() + " already exists.");
            return false;
        }
        
        patients.put(patient.getPatientId(), patient);
        System.out.println("Patient " + patient.getFullName() + " registered successfully.");
        return true;
    }
    
    /**
     * Searches for a patient by their Patient ID.
     * @param patientId The patient ID to search for
     * @return Patient object if found, null otherwise
     */
    public Patient searchPatient(String patientId) {
        Patient patient = patients.get(patientId);
        if (patient == null) {
            System.out.println("Patient with ID " + patientId + " not found.");
        }
        return patient;
    }
    
    /**
     * Updates an existing patient's details.
     * @param patientId Patient ID to update
     * @param updatedPatient Patient object with new details
     * @return true if update successful, false otherwise
     */
    public boolean updatePatient(String patientId, Patient updatedPatient) {
        if (!patients.containsKey(patientId)) {
            System.out.println("Error: Patient with ID " + patientId + " not found.");
            return false;
        }
        
        // Remove old patient and add updated one (preserve original ID)
        patients.remove(patientId);
        patients.put(patientId, updatedPatient);
        System.out.println("Patient " + patientId + " updated successfully.");
        return true;
    }
    
    /**
     * Deletes a patient from the system.
     * @param patientId Patient ID to delete
     * @return true if deletion successful, false otherwise
     */
    public boolean deletePatient(String patientId) {
        if (!patients.containsKey(patientId)) {
            System.out.println("Error: Patient with ID " + patientId + " not found.");
            return false;
        }
        
        patients.remove(patientId);
        System.out.println("Patient " + patientId + " deleted successfully.");
        return true;
    }
    
    /**
     * Gets all registered patients.
     * @return List of all patients
     */
    public List<Patient> getAllPatients() {
        return new ArrayList<>(patients.values());
    }
    
    /**
     * Displays all registered patients with their details.
     */
    public void displayAllPatients() {
        System.out.println("\n=== ALL REGISTERED PATIENTS ===");
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }
        
        for (Patient patient : patients.values()) {
            System.out.println("------------------------");
            patient.displayDetails();
        }
    }
    
    /**
     * Gets the total number of registered patients.
     * @return Total patient count
     */
    public int getTotalPatients() {
        return patients.size();
    }
    
    /**
     * Sorts patients by surname (last name).
     * @return Sorted list of patients by last name
     */
    public List<Patient> sortBySurname() {
        List<Patient> sortedList = new ArrayList<>(patients.values());
        sortedList.sort((p1, p2) -> p1.getLastName().compareToIgnoreCase(p2.getLastName()));
        return sortedList;
    }
    
    /**
     * Sorts patients by Patient ID.
     * @return Sorted list of patients by ID
     */
    public List<Patient> sortByPatientId() {
        List<Patient> sortedList = new ArrayList<>(patients.values());
        sortedList.sort((p1, p2) -> p1.getPatientId().compareTo(p2.getPatientId()));
        return sortedList;
    }
}
