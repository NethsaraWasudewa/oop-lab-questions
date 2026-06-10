/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q02;

public class ProductBillTest {
    public static void main(String[] args) {
        // Passing "two" instead of "2" to trigger the format error
        ProductBill bill = new ProductBill("1500.00", "two");
        
        try {
            double total = bill.calculateTotal();
            System.out.println("Total: " + total);
        } catch (NumberFormatException e) {
            // Exception occurs because the word "two" contains letters and cannot be parsed into a numeric integer.
            System.out.println("Error: Price and quantity must be valid numbers.");
        } finally {
            System.out.println("Product bill calculation completed.");
        }
        
        System.out.println("Program continues...");
    }
}
