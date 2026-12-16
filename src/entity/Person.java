package entity;

// Abstract parent class for Employee and Manager
public abstract class Person {

    private String firstName;
    private String lastName;

    // Default constructor
    public Person() {
        firstName = "Unknown";
        lastName = "Person";
    }

    // Parameterized constructor
    public Person(String firstName, String lastName) {
        setFirstName(firstName);
        setLastName(lastName);
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name is required");
        }
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name is required");
        }
        this.lastName = lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    // Each child class must provide its own role description
    public abstract String getRoleDescription();
}
