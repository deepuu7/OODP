package week3;

final class ImmutableName {
    private final String firstName;
    private final String lastName;

    public ImmutableName(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getFullName() { return firstName + " " + lastName; }
}

public class task3 {
    public static void main(String[] args) {
        ImmutableName name = new ImmutableName("Rohan", "Thapa");
        System.out.println("Created Name: " + name.getFullName());

        // Attempting to change fields causes compilation error:
        // name.firstName = "Ram"; // Error: cannot assign a value to final variable firstName
        // There are also no setter methods available.

        System.out.println("Name remains unchanged: " + name.getFullName());
    }
}