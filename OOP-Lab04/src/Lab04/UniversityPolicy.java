/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lab04;

/**
 *
 * @author Maleesha Nethsara
 */
public class UniversityPolicy {
    
}

public final class UniversityPolicy {
    public static final String UNIVERSITY_NAME = "Tech Valley University";
    public static final double BONUS_RATE = 0.05; // 5% bonus

    public static void showPolicyHeader() {
        System.out.println("=== University Payment Policy ===");
    }

    public static double calculateBonus(double monthlyPayment) {
        return monthlyPayment * BONUS_RATE;
    }
    
    /*
     * Why a final class should not be inherited:
     * Marking the class as 'final' prevents other classes from altering or 
     * overriding fundamental university rules and constants.
     */
}