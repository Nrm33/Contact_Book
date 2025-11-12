import java.io.*;
import java.util.ArrayList;

public class PhoneBook {
    private ArrayList<Contact> contacts;
    private final String fileName = "contacts.txt";

    // Constructor: initializes list and loads from file
    public PhoneBook() {
        contacts = new ArrayList<>();
        loadContacts();
    }

    // Add a new contact
    public void addContact(Contact contact) {
        contacts.add(contact);
        saveContacts();
        System.out.println("✅ Contact added successfully!");
    }

    // Search a contact by name
    public void searchContact(String name) {
        boolean found = false;
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) {
            System.out.println("❌ Contact not found!");
        }
    }

    // Delete a contact by name
    public void deleteContact(String name) {
        boolean removed = contacts.removeIf(c -> c.getName().equalsIgnoreCase(name));
        if (removed) {
            saveContacts();
            System.out.println("🗑️ Contact deleted successfully!");
        } else {
            System.out.println("❌ Contact not found!");
        }
    }

    // Display all contacts
    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found!");
            return;
        }
        System.out.println("\n----- ALL CONTACTS -----");
        for (Contact c : contacts) {
            System.out.println(c);
        }
    }

    // Save contacts to text file
    private void saveContacts() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Contact c : contacts) {
                writer.write(c.getName() + "," + c.getType() + "," + c.getPhoneNumber());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving contacts: " + e.getMessage());
        }
    }

    // Load contacts from text file
    private void loadContacts() {
        File file = new File(fileName);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String name = parts[0];
                    int type = Integer.parseInt(parts[1]);
                    String phone = parts[2];
                    contacts.add(new Contact(name, type, phone));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading contacts: " + e.getMessage());
        }
    }
}
