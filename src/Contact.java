public class Contact {
    private String name;
    private int type; // 1 = Personal, 2 = Work
    private String phoneNumber;

    // Constructor
    public Contact(String name, int type, String phoneNumber) {
        this.name = name;
        this.type = type;
        this.phoneNumber = phoneNumber;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getType() {
        return type;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Convert type number into readable text
    private String getTypeName() {
        return (type == 1) ? "Personal" : "Work";
    }

    // Override toString() for readable display
    @Override
    public String toString() {
        return "Name: " + name + ", Type: " + getTypeName() + ", Phone: " + phoneNumber;
    }
}
