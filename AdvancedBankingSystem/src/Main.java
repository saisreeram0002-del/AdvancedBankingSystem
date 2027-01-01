import model.*;
import service.*;
import ui.*;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static BankingService bankingService =
            new BankingService();

    private static AuthenticationService authenticationService =
            new AuthenticationService(bankingService);

    private static InterestService interestService =
            new InterestService();

    private static MainMenu mainMenu = new MainMenu();

    private static final String ADMIN_ID = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    public static void main(String[] args) {

        mainMenu.displayWelcome();

        boolean running = true;

        while (running) {

            mainMenu.displayMenu();

            int choice = mainMenu.getChoice();

            switch (choice) {

                case 1:
                    registerCustomer();
                    break;

                case 2:
                    customerLogin();
                    break;

                case 3:
                    adminLogin();
                    break;

                case 4:
                    mainMenu.displayExit();
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        scanner.close();
    }

    // Customer registration
    private static void registerCustomer() {

        try {

            System.out.println("\nCUSTOMER REGISTRATION");

            System.out.print("Enter Customer ID: ");
            String id = scanner.nextLine();

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Phone: ");
            String phone = scanner.nextLine();

            System.out.print("Enter Email: ");
            String email = scanner.nextLine();

            System.out.print("Create Password: ");
            String password = scanner.nextLine();

            authenticationService.register(
                    id, name, phone, email, password
            );

            String accountNumber =
                    "AC" + System.currentTimeMillis();

            bankingService.createSavingsAccount(
                    accountNumber,
                    id,
                    BigDecimal.ZERO
            );

            System.out.println("Savings account created!");

            System.out.println(
                    "Your Account Number: " + accountNumber
            );

        } catch (RuntimeException e) {

            System.out.println(
                    "Registration Error: " + e.getMessage()
            );
        }
    }

    // Customer login
    private static void customerLogin() {

        System.out.println("\nCUSTOMER LOGIN");

        System.out.print("Enter Customer ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        if (authenticationService.login(id, password)) {

            // Retrieve account number from permanent storage
            String accountNumber =
                    bankingService.getAccountNumberForCustomer(id);

            if (accountNumber == null) {

                System.out.println(
                        "No account found for this customer."
                );

                return;
            }

            System.out.println(
                    "Account Number: " + accountNumber
            );

            customerDashboard(id, accountNumber);
        }
    }

    // Customer dashboard
    private static void customerDashboard(
            String customerId, String accountNumber) {

        CustomerMenu menu = new CustomerMenu(scanner);

        boolean loggedIn = true;

        while (loggedIn) {

            menu.displayMenu();

            int choice = menu.getChoice();

            try {

                switch (choice) {

                    case 1:

                        System.out.println(
                                "Account Balance: Rs. "
                                + bankingService.checkBalance(accountNumber)
                        );

                        break;

                    case 2:

                        System.out.print("Enter deposit amount: ");

                        BigDecimal depositAmount =
                                new BigDecimal(scanner.nextLine());

                        bankingService.deposit(
                                accountNumber, depositAmount
                        );

                        System.out.println("Deposit successful!");

                        break;

                    case 3:

                        System.out.print("Enter withdrawal amount: ");

                        BigDecimal withdrawAmount =
                                new BigDecimal(scanner.nextLine());

                        bankingService.withdraw(
                                accountNumber, withdrawAmount
                        );

                        System.out.println("Withdrawal successful!");

                        break;

                    case 4:

                        System.out.print(
                                "Enter receiver account number: "
                        );

                        String targetAccount = scanner.nextLine();

                        System.out.print("Enter transfer amount: ");

                        BigDecimal transferAmount =
                                new BigDecimal(scanner.nextLine());

                        bankingService.transfer(
                                accountNumber,
                                targetAccount,
                                transferAmount
                        );

                        System.out.println("Transfer successful!");

                        break;

                    case 5:

                        bankingService.displayTransactionHistory(
                                accountNumber
                        );

                        break;

                    case 6:

                        Account account =
                                bankingService.findAccount(accountNumber);

                        interestService.displayInterest(account);

                        break;

                    case 7:

                        authenticationService.logout();

                        menu.displayLogout();

                        loggedIn = false;

                        break;

                    default:

                        System.out.println("Invalid choice!");
                }

            } catch (RuntimeException e) {

                System.out.println(
                        "Error: " + e.getMessage()
                );
            }
        }
    }

    // Administrator login
    private static void adminLogin() {

        System.out.println("\nADMIN LOGIN");

        System.out.print("Enter Admin ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Admin Password: ");
        String password = scanner.nextLine();

        if (ADMIN_ID.equals(id)
                && ADMIN_PASSWORD.equals(password)) {

            System.out.println("Admin login successful!");

            adminDashboard();

        } else {

            System.out.println("Invalid admin credentials!");
        }
    }

    // Administrator dashboard
    private static void adminDashboard() {

        AdminMenu menu = new AdminMenu(scanner);

        boolean loggedIn = true;

        while (loggedIn) {

            menu.displayMenu();

            int choice = menu.getChoice();

            switch (choice) {

                case 1:

                    bankingService.displayAllCustomers();

                    break;

                case 2:

                    bankingService.displayAllAccounts();

                    break;

                case 3:

                    System.out.println(
                            "Banking records displayed above."
                    );

                    bankingService.displayAllCustomers();

                    bankingService.displayAllAccounts();

                    break;

                case 4:

                    menu.displayLogout();

                    loggedIn = false;

                    break;

                default:

                    System.out.println("Invalid choice!");
            }
        }
    }
}