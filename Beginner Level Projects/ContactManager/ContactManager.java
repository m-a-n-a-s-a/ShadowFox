

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ContactManager {
    private ArrayList<Contact> contacts = new ArrayList<>();
    private final String FILE_NAME = "contacts.txt";
    private Scanner sc = new Scanner(System.in);

    public ContactManager() {
        loadFromFile();
    }

    public void addContact() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        for (Contact c : contacts) {
            if (c.getPhone().equals(phone) || c.getEmail().equalsIgnoreCase(email)) {
                System.out.println(" Duplicate contact! Not added.");
                return;
            }
        }

        contacts.add(new Contact(name, phone, email));
        System.out.println(" Contact added successfully!");
        saveToFile();
    }

    public void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }
        for (Contact c : contacts) {
            System.out.println(c);
        }
    }

    public void searchContact() {
        System.out.print("Enter keyword to search: ");
        String keyword = sc.nextLine().toLowerCase();
        boolean found = false;

        for (Contact c : contacts) {
            if (c.getName().toLowerCase().contains(keyword) ||
                c.getPhone().contains(keyword) ||
                c.getEmail().toLowerCase().contains(keyword)) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) System.out.println(" No matching contacts found.");
    }

    public void updateContact() {
        System.out.print("Enter phone of contact to update: ");
        String phone = sc.nextLine();
        for (Contact c : contacts) {
            if (c.getPhone().equals(phone)) {
                System.out.print("Enter new Name: ");
                c.setName(sc.nextLine());
                System.out.print("Enter new Email: ");
                c.setEmail(sc.nextLine());
                System.out.println(" Contact updated successfully!");
                saveToFile();
                return;
            }
        }
        System.out.println(" Contact not found!");
    }

    public void deleteContact() {
        System.out.print("Enter phone of contact to delete: ");
        String phone = sc.nextLine();
        for (Contact c : contacts) {
            if (c.getPhone().equals(phone)) {
                contacts.remove(c);
                System.out.println(" Contact deleted successfully!");
                saveToFile();
                return;
            }
        }
        System.out.println(" Contact not found!");
    }

    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Contact c : contacts) {
                pw.println(c.getName() + "," + c.getPhone() + "," + c.getEmail());
            }
        } catch (IOException e) {
            System.out.println(" Error saving contacts: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    contacts.add(new Contact(parts[0], parts[1], parts[2]));
                }
            }
        } catch (IOException e) {
            System.out.println("No previous contacts found. Starting fresh.");
        }
    }
}