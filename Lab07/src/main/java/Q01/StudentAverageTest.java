/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q01;

public class StudentAverageTest {
    public static void main(String[] args) {
        // Creating object with 0 students to trigger the error
        StudentAverageCalculator calculator = new StudentAverageCalculator(500, 0);
        
        try {
            int average = calculator.calculateAverage();
            System.out.println("Average: " + average);
        } catch (ArithmeticException e) {
            // Exception occurs because integer division by zero is mathematically undefined.
            System.out.println("Error: Number of students cannot be zero.");
        } finally {
            System.out.println("Average calculation completed.");
        }
        
        System.out.println("Program continues...");
    }
}