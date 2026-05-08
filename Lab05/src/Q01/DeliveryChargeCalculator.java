/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q01;

public class DeliveryChargeCalculator {

    // Returns the base charge [cite: 129]
    public double calculateCharge(double baseCharge) {
        return baseCharge;
    }

    // Returns base charge + distance charge (100.0 per km) [cite: 130, 132]
    public double calculateCharge(double baseCharge, double distanceKm) {
        return baseCharge + (distanceKm * 100.0);
    }

    // Returns base charge + distance charge + weight charge (50.0 per kg) [cite: 133, 138]
    public double calculateCharge(double baseCharge, double distanceKm, double weightKg) {
        return baseCharge + (distanceKm * 100.0) + (weightKg * 50.0);
    }

    // Adds an extra charge only if express delivery is selected (500.0) [cite: 134, 140]
    public double calculateCharge(double baseCharge, boolean expressDelivery) {
        if (expressDelivery) {
            return baseCharge + 500.0;
        }
        return baseCharge;
    }
}
