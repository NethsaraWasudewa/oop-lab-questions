/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lab04;

/**
 *
 * @author Maleesha Nethsara
 */
public class StaffMember {
    
}

public abstract class StaffMember {
    private String fullName;
    private final String staffId;
    protected String department;
    
    // Constructor
    public StaffMember(String fullName, String staffId, String department) {
        this.fullName = fullName;
        this.staffId = staffId;
        this.department = department;
    }
    
    // Getters
    public String getFullName() {
        return fullName;
    }

    public String getStaffId() {
        return staffId;
    }

    public String getDepartment() {
        return department;
    }
    
    // Final method for basic details
    public final void displayBasicDetails() {
        System.out.println("Name: " + fullName);
        System.out.println("Staff ID: " + staffId);
        System.out.println("Department: " + department);
    }
    
    // Abstract method
    public abstract double calculateMonthlyPayment();
    
    /* * Why StaffMember is abstract: 
     * StaffMember is a general concept, and we shouldn't create a generic 
     * staff object directly. Only specific roles (like Lecturer) should be instantiated.
     */
}
// Add variable at the top
    private static int staffCount = 0;

    // Inside the constructor, add:
    // staffCount++;

    // Add these methods:
    public static void showSystemName() {
        System.out.println("Campus Staff Payment System");
    }

    public static int getStaffCount() {
        return staffCount;
    }
    
    /*
     * Why staffCount is static:
     * Static variables belong to the class rather than a specific object. This allows 
     * all staff objects to share the same variable to maintain an accurate total tally.
     */
public void changeDepartment(String newDepartment) {
        if (newDepartment != null && !newDepartment.trim().isEmpty()) {
            this.department = newDepartment;
        }
    }

    public final void showCommonNotice() {
        System.out.println("Notice: Please submit timesheets by the 25th of the month.");
    }
    
    /*
     * Why changeDepartment(...) is useful for controlled updates:
     * It prevents direct external modification of variables, allowing the class to 
     * validate the input (like checking if it's empty) before applying the change.
     */
