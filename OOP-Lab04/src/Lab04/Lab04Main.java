/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lab04;

/**
 *
 * @author Maleesha Nethsara
 */
public class Lab04Main {
    
}

public class Lab04Main {
    public static void main(String[] args) {
        // 1. Show System Name & Policy Header
        StaffMember.showSystemName();
        System.out.println("University: " + UniversityPolicy.UNIVERSITY_NAME);
        UniversityPolicy.showPolicyHeader();
        System.out.println("------------------------------------------");

        // 2. Create exactly 3 staff objects
        Lecturer lec1 = new Lecturer("Alice Smith", "L01", "Computing", 3, 1200);
        Lecturer lec2 = new Lecturer("Bob Jones", "L02", "Business", 4, 1100);
        LabAssistant lab1 = new LabAssistant("Charlie Brown", "LA01", "Computing", 120, 15);

        // 3. Change department of one object
        lec2.changeDepartment("Management");

        // 4. Display all 3 members and print their monthly payments
        System.out.println("\n--- Staff Details ---");
        lec1.displayLecturerDetails();
        System.out.println("Monthly Payment: $" + lec1.calculateMonthlyPayment());
        lec1.showCommonNotice();
        System.out.println();

        lec2.displayLecturerDetails();
        System.out.println("Monthly Payment: $" + lec2.calculateMonthlyPayment());
        lec2.showCommonNotice();
        System.out.println();

        lab1.displayLabAssistantDetails();
        System.out.println("Monthly Payment: $" + lab1.calculateMonthlyPayment());
        lab1.showCommonNotice();
        System.out.println();

        // 5. Calculate and print total monthly payment
        double totalPayment = lec1.calculateMonthlyPayment() + lec2.calculateMonthlyPayment() + lab1.calculateMonthlyPayment();
        System.out.println("--- System Summary ---");
        System.out.println("Total Monthly Payment for all staff: $" + totalPayment);
        
        // 6. Print total number of created staff objects
        System.out.println("Total Staff Members Created: " + StaffMember.getStaffCount());
    }
}