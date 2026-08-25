/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hospitalmanagement;
import java.util.*;

/**
 *
 * @author anomp
 */
public class HospitalManagement {

    private PatientService patientService;
    private BedService bedService;
    private Scanner scanner;
    
    public HospitalManagement() {
        this.patientService = new PatientService();
        this.bedService = new BedService(patientService);
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Main method to start the application.
     */
    public static void main(String[] args) {
        HospitalManagement hospitalManagement = new HospitalManagement();
        hospitalManagement.start(); // FIX: Call the start method
    }
    
    /**
     * Starts the main application loop.
     */
    public void start() {
        System.out.println("========================================");
        System.out.println("   HOSPITAL MANAGEMENT SYSTEM");
        System.out.println("========================================");
        
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getChoice(1, 8);
            
            switch (choice) {
                case 1:
                    managePatients();
                    break;
                case 2:
                    manageBeds();
                    break;
                case 3:
                    generateReports();
                    break;
                case 4:
                    // Quick actions - allocate bed
                    allocateBedMenu();
                    break;
                case 5:
                    // Quick actions - release bed
                    releaseBedMenu();
                    break;
                case 6:
                    displayWardLayout();
                    break;
                case 7:
                    displayAllPatients();
                    break;
                case 8:
                    System.out.println("Thank you for using the Hospital Management System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    /**
     * Displays the main menu.
     */
    private void displayMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Patient Management");
        System.out.println("2. Bed Management");
        System.out.println("3. Reports");
        System.out.println("4. Allocate Bed (Quick Action)");
        System.out.println("5. Release Bed (Quick Action)");
        System.out.println("6. Display Ward Layout");
        System.out.println("7. Display All Patients");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }
    
    /**
     * Handles patient management menu.
     */
    private void managePatients() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- PATIENT MANAGEMENT ---");
            System.out.println("1. Register New Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Display All Patients");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");
            
            int choice = getChoice(1, 6);
            
            switch (choice) {
                case 1:
                    registerPatient();
                    break;
                case 2:
                    searchPatientMenu();
                    break;
                case 3:
                    updatePatientMenu();
                    break;
                case 4:
                    deletePatientMenu();
                    break;
                case 5:
                    displayAllPatients();
                    break;
                case 6:
                    back = true;
                    break;
            }
        }
    }
    
    /**
     * Handles bed management menu.
     */
    private void manageBeds() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- BED MANAGEMENT ---");
            System.out.println("1. Allocate Bed");
            System.out.println("2. Release Bed");
            System.out.println("3. Display Ward Layout");
            System.out.println("4. Display Available Beds");
            System.out.println("5. Display Occupied Beds");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");
            
            int choice = getChoice(1, 6);
            
            switch (choice) {
                case 1:
                    allocateBedMenu();
                    break;
                case 2:
                    releaseBedMenu();
                    break;
                case 3:
                    displayWardLayout();
                    break;
                case 4:
                    bedService.displayAvailableBeds();
                    break;
                case 5:
                    bedService.displayOccupiedBeds();
                    break;
                case 6:
                    back = true;
                    break;
            }
        }
    }
    
    /**
     * Generates and displays all reports.
     */
    private void generateReports() {
        System.out.println("\n=== REPORTS ===");
        
        // Display all patients
        patientService.displayAllPatients();
        
        // Display bed reports
        bedService.displayAvailableBeds();
        bedService.displayOccupiedBeds();
        
        // Display statistics
        System.out.println("\n=== STATISTICS ===");
        System.out.println("Total Registered Patients: " + patientService.getTotalPatients());
        System.out.println("Total Occupied Beds: " + bedService.getOccupiedBedCount());
        System.out.printf("Ward Occupancy Percentage: %.2f%%\n", bedService.getOccupancyPercentage());
    }
    
    /**
     * Registers a new patient.
     */
    private void registerPatient() {
        System.out.println("\n--- REGISTER NEW PATIENT ---");
        
        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine().trim();
        
        // Check if ID already exists
        if (patientService.searchPatient(patientId) != null) {
            System.out.println("Patient ID already exists!");
            return;
        }
        
        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine().trim();
        
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine().trim();
        
        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine().trim();
        
        System.out.print("Enter Medical Condition: ");
        String condition = scanner.nextLine().trim();
        
        // Select patient category
        System.out.println("Select Patient Category:");
        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");
        System.out.print("Enter choice (1-3): ");
        int categoryChoice = scanner.nextInt();
        scanner.nextLine();
        
        PatientCategory category;
        switch (categoryChoice) {
            case 1:
                category = PatientCategory.INPATIENT;
                break;
            case 2:
                category = PatientCategory.OUTPATIENT;
                break;
            case 3:
                category = PatientCategory.EMERGENCY;
                break;
            default:
                System.out.println("Invalid choice. Defaulting to Outpatient.");
                category = PatientCategory.OUTPATIENT;
        }
        
        Patient newPatient;
        if (category == PatientCategory.INPATIENT) {
            // For inpatients, we allocate a bed immediately
            System.out.println("Note: Bed will be allocated automatically.");
            newPatient = new Inpatient(patientId, firstName, lastName, age, gender, condition, null, null);
        } else {
            newPatient = new Patient(patientId, firstName, lastName, age, gender, condition, category);
        }
        
        boolean registered = patientService.registerPatient(newPatient);
        
        if (registered && category == PatientCategory.INPATIENT) {
            // Auto-allocate bed for inpatient
            bedService.allocateBed(patientId);
        }
    }
    
    /**
     * Menu to search for a patient.
     */
    private void searchPatientMenu() {
        System.out.print("\nEnter Patient ID to search: ");
        String patientId = scanner.nextLine().trim();
        Patient patient = patientService.searchPatient(patientId);
        if (patient != null) {
            System.out.println("\nPatient found:");
            System.out.println("------------------------");
            patient.displayDetails();
        }
    }
    
    /**
     * Menu to update a patient.
     */
    private void updatePatientMenu() {
        System.out.print("\nEnter Patient ID to update: ");
        String patientId = scanner.nextLine().trim();
        
        Patient existingPatient = patientService.searchPatient(patientId);
        if (existingPatient == null) {
            return;
        }
        
        System.out.println("Current details:");
        existingPatient.displayDetails();
        
        System.out.println("\nEnter new details (press Enter to keep current value):");
        
        System.out.print("First Name (" + existingPatient.getFirstName() + "): ");
        String firstName = scanner.nextLine().trim();
        if (firstName.isEmpty()) firstName = existingPatient.getFirstName();
        
        System.out.print("Last Name (" + existingPatient.getLastName() + "): ");
        String lastName = scanner.nextLine().trim();
        if (lastName.isEmpty()) lastName = existingPatient.getLastName();
        
        System.out.print("Age (" + existingPatient.getAge() + "): ");
        String ageStr = scanner.nextLine().trim();
        int age = existingPatient.getAge();
        if (!ageStr.isEmpty()) {
            try {
                age = Integer.parseInt(ageStr);
            } catch (NumberFormatException e) {
                System.out.println("Invalid age. Keeping current value.");
            }
        }
        
        System.out.print("Gender (" + existingPatient.getGender() + "): ");
        String gender = scanner.nextLine().trim();
        if (gender.isEmpty()) gender = existingPatient.getGender();
        
        System.out.print("Medical Condition (" + existingPatient.getMedicalCondition() + "): ");
        String condition = scanner.nextLine().trim();
        if (condition.isEmpty()) condition = existingPatient.getMedicalCondition();
        
        // Keep the same category
        Patient updatedPatient = new Patient(patientId, firstName, lastName, age, gender, condition, existingPatient.getCategory());
        patientService.updatePatient(patientId, updatedPatient);
    }
    
    /**
     * Menu to delete a patient.
     */
    private void deletePatientMenu() {
        System.out.print("\nEnter Patient ID to delete: ");
        String patientId = scanner.nextLine().trim();
        
        Patient patient = patientService.searchPatient(patientId);
        if (patient == null) {
            return;
        }
        
        // If patient is an inpatient, release their bed first
        if (patient.getCategory() == PatientCategory.INPATIENT) {
            bedService.releaseBed(patientId);
        }
        
        System.out.print("Are you sure you want to delete this patient? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        if (confirm.equals("y")) {
            patientService.deletePatient(patientId);
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    /**
     * Menu to allocate a bed.
     */
    private void allocateBedMenu() {
        System.out.print("\nEnter Patient ID to allocate bed: ");
        String patientId = scanner.nextLine().trim();
        bedService.allocateBed(patientId);
    }
    
    /**
     * Menu to release a bed.
     */
    private void releaseBedMenu() {
        System.out.print("\nEnter Patient ID to release bed: ");
        String patientId = scanner.nextLine().trim();
        bedService.releaseBed(patientId);
    }
    
    /**
     * Displays all patients.
     */
    private void displayAllPatients() {
        patientService.displayAllPatients();
    }
    
    /**
     * Displays ward layout.
     */
    private void displayWardLayout() {
        bedService.displayWardLayout();
    }
    
    /**
     * Gets a numeric choice from the user within a range.
     * @param min Minimum valid choice
     * @param max Maximum valid choice
     * @return Valid choice
     */
    private int getChoice(int min, int max) {
        while (true) {
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.print("Please enter a number between " + min + " and " + max + ": ");
            } catch (Exception e) {
                scanner.nextLine(); // clear invalid input
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
}