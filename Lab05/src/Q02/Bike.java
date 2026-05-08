/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q02;

public class Bike extends Vehicle {
    private int numberOfHours;  // [cite: 180]
    private double hourlyRate;  // [cite: 181]

    public Bike(String vehicleNumber, String brand, int numberOfHours, double hourlyRate) {
        super(vehicleNumber, brand); // [cite: 182]
        this.numberOfHours = numberOfHours;
        this.hourlyRate = hourlyRate;
    }

    @Override // [cite: 186]
    public double calculateRentalCost() { // [cite: 183]
        super.calculateRentalCost(); // [cite: 184]
        return numberOfHours * hourlyRate; // [cite: 185]
    }
}