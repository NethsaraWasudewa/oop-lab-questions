/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q03;

public class StudentMarkReportTest {
    public static void main(String[] args) {
        String[] marks = {"78", "82", "absent", "90"};
        StudentMarkReport report = new StudentMarkReport(marks);

        // First Test: Invalid Array Index
        try {
            report.getMarkAt(6);
        } catch (ArrayIndexOutOfBoundsException e) {
            // Exception occurs because the array only has 4 elements (indices 0 to 3). Index 6 does not exist.
            System.out.println("Error: Selected mark position does not exist.");
        } finally {
            System.out.println("Array access checking completed.");
        }

        // Second Test: Invalid Number Format
        try {
            report.getMarkAt(2); 
        } catch (NumberFormatException e) {
            // Exception occurs because the value at index 2 is the word "absent", which cannot be converted into an integer.
            System.out.println("Error: Selected mark is not a valid number.");
        } finally {
            System.out.println("Number conversion checking completed.");
        }

        System.out.println("Report checking completed.");
    }
}
