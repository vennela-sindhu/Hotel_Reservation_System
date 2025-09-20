package model;

public class Customer {
    private final String firstName;
    private final String lastName;
    private final String email;
        public Customer(String firstName, String lastName, String email) {
            if (!email.matches("^\\w+@\\w+\\.\\w{2,}$")) {
                throw new IllegalArgumentException("Invalid email format");
            }
            this.firstName = firstName;
            this.lastName = lastName;
            this.email = email;
        }
    
        @Override
        public String toString() {
            return firstName + " " + lastName + " (" + email + ")";
        }
        
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    
}
