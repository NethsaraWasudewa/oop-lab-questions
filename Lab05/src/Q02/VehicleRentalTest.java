/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q02;

public class VehicleRentalTest {
    public static void main(String[] args) {
        // Store objects using Vehicle references [cite: 192, 195, 196]
        Vehicle vehicle1 = new Car("C-1234", "Toyota", 3, 5000.0); // [cite: 190]
        Vehicle vehicle2 = new Bike("B-5678", "Honda", 5, 200.0);  // [cite: 191]

        // Call methods for Car
        System.out.println("--- Car Details ---");
        vehicle1.displayVehicleInfo(); // [cite: 193]
        System.out.println("Total Cost: Rs. " + vehicle1.calculateRentalCost()); // [cite: 193]

        // Call methods for Bike
        System.out.println("\n--- Bike Details ---");
        vehicle2.displayVehicleInfo(); // [cite: 193]
        System.out.println("Total Cost: Rs. " + vehicle2.calculateRentalCost()); // [cite: 193]

        /*
         * Why this is runtime polymorphism:
         * Even though vehicle1 and vehicle2 are declared as 'Vehicle' types, Java looks at the 
         * actual object type in memory (Car and Bike) at runtime. It then executes the 
         * overridden calculateRentalCost() method specific to the child class[cite: 23].
         */
    }
}
