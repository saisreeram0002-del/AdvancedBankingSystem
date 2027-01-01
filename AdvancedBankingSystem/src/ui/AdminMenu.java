package ui;

import java.util.Scanner;

public class AdminMenu {

    private Scanner scanner;

    // Constructor
    public AdminMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    // Display admin menu
    public void displayMenu() {

        System.out.println("\n");
        System.out.println("======================================");
        System.out.println("           ADMIN DASHBOARD");
        System.out.println("======================================");

        System.out.println("1. View All Customers");
        System.out.println("2. View All Accounts");
        System.out.println("3. View Banking Statistics");
        System.out.println("4. Logout");

        System.out.println("--------------------------------------");
        System.out.print("Enter your choice: ");
    }

    // Get admin choice
    public int getChoice() {

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Enter a number.");
            scanner.next();
            System.out.print("Enter your choice: ");
        }

        int choice = scanner.nextInt();
        scanner.nextLine();

        return choice;
    }

    // Display welcome message
    public void displayWelcome() {

        System.out.println("\nWelcome, Administrator!");
        System.out.println("Admin login successful.");
    }

    // Display logout message
    public void displayLogout() {

        System.out.println("\nAdmin logged out successfully.");
    }
}