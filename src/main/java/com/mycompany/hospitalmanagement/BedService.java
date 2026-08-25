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
public class BedService {
    
    // Constants
    private static final int TOTAL_BEDS = 20;
    private static final int ROWS = 4;
    private static final int COLS = 5;
    
    // Map to track which bed is occupied by which inpatient (bedNumber -> patientId)
    private Map<String, String> bedOccupancy;
    // 2D array to store bed numbers by their position
    private String[][] bedLayout;
    // Reference to patient service for patient lookup
    private PatientService patientService;
    
    /**
     * Constructor initializes the bed layout and occupancy tracking.
     * @param patientService Reference to patient service for patient lookup
     */
    public BedService(PatientService patientService) {
        this.patientService = patientService;
        this.bedOccupancy = new HashMap<>();
        initializeBedLayout();
    }
    
    /**
     * Initializes the 4x5 bed layout with bed numbers B01 to B20.
     */
    private void initializeBedLayout() {
        bedLayout = new String[ROWS][COLS];
        int bedCounter = 1;
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                // Format bed number as B01, B02, etc.
                bedLayout[row][col] = String.format("B%02d", bedCounter++);
            }
        }
    }
    
    /**
     * Gets all bed numbers in the ward.
     * @return List of all bed numbers
     */
    public List<String> getAllBedNumbers() {
        List<String> beds = new ArrayList<>();
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                beds.add(bedLayout[row][col]);
            }
        }
        return beds;
    }
    
    /**
     * Gets the bed layout as a 2D array.
     * @return 2D array of bed numbers
     */
    public String[][] getBedLayout() {
        return bedLayout;
    }
    
    /**
     * Allocates an available bed to an inpatient.
     * @param patientId The inpatient's patient ID
     * @return true if bed allocated successfully, false otherwise
     */
    public boolean allocateBed(String patientId) {
        // Check if patient exists
        Patient patient = patientService.searchPatient(patientId);
        if (patient == null) {
            System.out.println("Patient not found.");
            return false;
        }
        
        // Check if patient is an inpatient
        if (patient.getCategory() != PatientCategory.INPATIENT) {
            System.out.println("Only inpatients can be allocated a bed.");
            return false;
        }
        
        // Check if patient already has a bed
        if (bedOccupancy.containsValue(patientId)) {
            System.out.println("Patient already has a bed allocated.");
            return false;
        }
        
        // Check if there are available beds
        List<String> availableBeds = getAvailableBeds();
        if (availableBeds.isEmpty()) {
            System.out.println("No beds available. All beds are occupied.");
            return false;
        }
        
        // Allocate the first available bed
        String bedNumber = availableBeds.get(0);
        bedOccupancy.put(bedNumber, patientId);
        
        // Update the inpatient's bed information
        if (patient instanceof Inpatient) {
            Inpatient inpatient = (Inpatient) patient;
            inpatient.setWardNumber("Ward 1"); // Single ward assumption
            inpatient.setBedNumber(bedNumber);
        }
        
        System.out.println("Bed " + bedNumber + " allocated to patient " + patientId + " successfully.");
        return true;
    }
    
    /**
     * Releases a bed when a patient is discharged.
     * @param patientId The patient to discharge
     * @return true if bed released successfully, false otherwise
     */
    public boolean releaseBed(String patientId) {
        // Check if patient exists
        Patient patient = patientService.searchPatient(patientId);
        if (patient == null) {
            System.out.println("Patient not found.");
            return false;
        }
        
        // Find which bed the patient occupies
        String bedNumber = null;
        for (Map.Entry<String, String> entry : bedOccupancy.entrySet()) {
            if (entry.getValue().equals(patientId)) {
                bedNumber = entry.getKey();
                break;
            }
        }
        
        if (bedNumber == null) {
            System.out.println("Patient does not have a bed allocated.");
            return false;
        }
        
        // Remove the patient from the bed
        bedOccupancy.remove(bedNumber);
        
        // Update the inpatient's bed information
        if (patient instanceof Inpatient) {
            Inpatient inpatient = (Inpatient) patient;
            inpatient.setWardNumber(null);
            inpatient.setBedNumber(null);
        }
        
        System.out.println("Bed " + bedNumber + " released successfully.");
        return true;
    }
    
    /**
     * Gets all available (empty) beds.
     * @return List of available bed numbers
     */
    public List<String> getAvailableBeds() {
        List<String> available = new ArrayList<>();
        List<String> allBeds = getAllBedNumbers();
        for (String bed : allBeds) {
            if (!bedOccupancy.containsKey(bed)) {
                available.add(bed);
            }
        }
        return available;
    }
    
    /**
     * Gets all occupied beds.
     * @return List of occupied bed numbers
     */
    public List<String> getOccupiedBeds() {
        return new ArrayList<>(bedOccupancy.keySet());
    }
    
    /**
     * Displays the complete ward layout with bed occupancy status.
     */
    public void displayWardLayout() {
        System.out.println("\n=== WARD LAYOUT (4 x 5) ===");
        System.out.println("Legend: [BXX] = Available, [BXX*] = Occupied\n");
        
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                String bedNumber = bedLayout[row][col];
                
                // Check if bed is occupied
                if (bedOccupancy.containsKey(bedNumber)) {
                    String patientId = bedOccupancy.get(bedNumber);
                    Patient patient = patientService.searchPatient(patientId);
                    String patientName = (patient != null) ? patient.getFirstName() : "Unknown";
                    System.out.printf("%-15s ", bedNumber + "*(" + patientName + ")");
                } else {
                    System.out.printf("%-15s ", bedNumber + " (Empty)");
                }
            }
            System.out.println(); // New line after each row
        }
        System.out.println("\n* = Occupied");
    }
    
    /**
     * Displays all available beds.
     */
    public void displayAvailableBeds() {
        List<String> available = getAvailableBeds();
        System.out.println("\n=== AVAILABLE BEDS ===");
        if (available.isEmpty()) {
            System.out.println("No beds available.");
        } else {
            System.out.println("Available beds: " + String.join(", ", available));
            System.out.println("Total available: " + available.size());
        }
    }
    
    /**
     * Displays all occupied beds.
     */
    public void displayOccupiedBeds() {
        List<String> occupied = getOccupiedBeds();
        System.out.println("\n=== OCCUPIED BEDS ===");
        if (occupied.isEmpty()) {
            System.out.println("No beds occupied.");
        } else {
            // Display occupied beds with patient names for better readability
            List<String> occupiedWithNames = new ArrayList<>();
            for (String bedNumber : occupied) {
                String patientId = bedOccupancy.get(bedNumber);
                Patient patient = patientService.searchPatient(patientId);
                String patientName = (patient != null) ? patient.getFirstName() : "Unknown";
                occupiedWithNames.add(bedNumber + " (" + patientName + ")");
            }
            System.out.println("Occupied beds: " + String.join(", ", occupiedWithNames));
            System.out.println("Total occupied: " + occupied.size());
        }
    }
    
    /**
     * Gets the total number of occupied beds.
     * @return Number of occupied beds
     */
    public int getOccupiedBedCount() {
        return bedOccupancy.size();
    }
    
    /**
     * Gets the total number of available beds.
     * @return Number of available beds
     */
    public int getAvailableBedCount() {
        return TOTAL_BEDS - bedOccupancy.size();
    }
    
    /**
     * Gets the ward occupancy percentage.
     * @return Occupancy percentage (0-100)
     */
    public double getOccupancyPercentage() {
        return (double) bedOccupancy.size() / TOTAL_BEDS * 100;
    }
    
    /**
     * Checks if a specific bed is available.
     * @param bedNumber Bed number to check
     * @return true if bed is available, false otherwise
     */
    public boolean isBedAvailable(String bedNumber) {
        return !bedOccupancy.containsKey(bedNumber);
    }
    
    /**
     * Gets the patient occupying a specific bed.
     * @param bedNumber Bed number
     * @return Patient ID or null if bed is available
     */
    public String getPatientOnBed(String bedNumber) {
        return bedOccupancy.get(bedNumber);
    }
}