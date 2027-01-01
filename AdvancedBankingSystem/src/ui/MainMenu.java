package ui;

import java.util.Scanner;

public class MainMenu {

    private Scanner scanner;

    public MainMenu() {
        scanner = new Scanner(System.in);
    }

    // Display main menu
    public void displayMenu() {

        System.out.println("\n");
        System.out.println("======================================");
        System.out.println("       ADVANCED BANKING SYSTEM");
        System.out.println("======================================");

        System.out.println("1. Customer Registration");
        System.out.println("2. Customer Login");
        System.out.println("3. Admin Login");
        System.out.println("4. Exit");

        System.out.println("--------------------------------------");
        System.out.print("Enter your choice: ");
    }

    // Get user's choice
    public int getChoice() {

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.next();
            System.out.print("Enter your choice: ");
        }

        int choice = scanner.nextInt();
        scanner.nextLine();

        return choice;
    }

    // Display welcome message
    public void displayWelcome() {

        System.out.println("\nWelcome to Advanced Banking System!");
        System.out.println("Secure and Simple Banking Experience");
    }

    // Display exit message
    public void displayExit() {

        System.out.println("\nThank you for using our Banking System!");
        System.out.println("Have a nice day!");
    }
}