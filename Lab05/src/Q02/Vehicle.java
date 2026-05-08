/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q02;

public class Vehicle {
    private String vehicleNumber; // [cite: 161]
    protected String brand;       // [cite: 162]

    // Constructor to initialize both values [cite: 163]
    public Vehicle(String vehicleNumber, String brand) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
    }

    public void displayVehicleInfo() { // [cite: 164]
        System.out.println("Vehicle Number: " + vehicleNumber + ", Brand: " + brand);
    }

    public double calculateRentalCost() { // [cite: 165]
        System.out.println("General vehicle rental cost calculation"); // [cite: 166]
        return 0.0; // [cite: 166]
    }
}
