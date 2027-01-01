package ui;

import java.util.Scanner;

public class CustomerMenu {

    private Scanner scanner;

    // Constructor
    public CustomerMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    // Display customer menu
    public void displayMenu() {

        System.out.println("\n");
        System.out.println("======================================");
        System.out.println("          CUSTOMER DASHBOARD");
        System.out.println("======================================");

        System.out.println("1. Check Account Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Transfer Money");
        System.out.println("5. Transaction History");
        System.out.println("6. Calculate Interest");
        System.out.println("7. Logout");

        System.out.println("--------------------------------------");
        System.out.print("Enter your choice: ");
    }

    // Get customer choice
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

    // Display customer welcome message
    public void displayWelcome(String customerName) {

        System.out.println("\nWelcome, " + customerName + "!");
        System.out.println("You are successfully logged in.");
    }

    // Display logout message
    public void displayLogout() {

        System.out.println("\nYou have been logged out successfully.");
    }
}