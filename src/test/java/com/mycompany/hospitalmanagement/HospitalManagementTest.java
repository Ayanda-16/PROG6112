/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.hospitalmanagement;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author anomp
 */
public class HospitalManagementTest {
    
    public HospitalManagementTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of main method, of class HospitalManagement.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        HospitalManagement.main(args);
        
    }

    /**
     * Test of start method, of class HospitalManagement.
     */
    @Test
    public void testStart() {
        System.out.println("start");
        HospitalManagement instance = new HospitalManagement();
        instance.start();
        
    }
    
}
