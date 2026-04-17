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
        Lecturer lec = new Lecturer("John Doe", "L001", "Computing", 4, 1500.0);
        lec.displayLecturerDetails();
        System.out.println("Monthly Payment: $" + lec.calculateMonthlyPayment());
    }
}
