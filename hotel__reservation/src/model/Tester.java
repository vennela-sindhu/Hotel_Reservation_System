package model;

public class Tester {
    public static void main(String[] args) {
        // Test invalid email
        try {
            Customer invalidCustomer = new Customer("First", "Last", "invalid-email");
            System.out.println("Test failed - should have thrown exception for invalid email");
        } catch (IllegalArgumentException e) {
            System.out.println("Successfully caught invalid email: " + e.getMessage());
        }

        // Test valid customer
        Customer validCustomer = new Customer("John", "Doe", "john@example.com");
        System.out.println("Successfully created customer: " + validCustomer);
    }
}