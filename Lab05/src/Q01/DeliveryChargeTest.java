/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q01;

public class DeliveryChargeTest {
    public static void main(String[] args) {
        // Create the calculator object [cite: 145]
        DeliveryChargeCalculator calc = new DeliveryChargeCalculator();
        
        double base = 200.0;
        
        // Call all overloaded methods and print results [cite: 146, 147]
        System.out.println("Base Charge Only: Rs. " + calc.calculateCharge(base));
        System.out.println("With Distance (5km): Rs. " + calc.calculateCharge(base, 5.0));
        System.out.println("With Distance (5km) & Weight (2kg): Rs. " + calc.calculateCharge(base, 5.0, 2.0));
        System.out.println("Express Delivery: Rs. " + calc.calculateCharge(base, true));
        System.out.println("Standard Delivery: Rs. " + calc.calculateCharge(base, false));
        
        /* * Why this is compile-time polymorphism:
         * This is compile-time polymorphism (method overloading) because the Java compiler 
         * determines exactly which calculateCharge() method to execute based on the number, 
         * type, and order of the arguments passed during the compilation phase[cite: 20].
         */
    }
}
