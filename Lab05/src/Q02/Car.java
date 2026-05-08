/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q02;

public class Car extends Vehicle {
    private int numberOfDays;   // [cite: 173]
    private double dailyRate;   // [cite: 174]

    public Car(String vehicleNumber, String brand, int numberOfDays, double dailyRate) {
        super(vehicleNumber, brand); // [cite: 175]
        this.numberOfDays = numberOfDays;
        this.dailyRate = dailyRate;
    }

    @Override // [cite: 186]
    public double calculateRentalCost() { // [cite: 176]
        super.calculateRentalCost(); // [cite: 177]
        return numberOfDays * dailyRate; // [cite: 178]
    }
}
