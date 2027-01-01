package service;

import model.Customer;
import model.Account;
import model.SavingsAccount;
import model.CurrentAccount;
import model.Transaction;
import storage.FileStorage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BankingService {

    private Map<String, Customer> customers;
    private Map<String, Account> accounts;
    private List<Transaction> transactions;

    private int transactionCounter = 1001;

    private FileStorage storage;

    // Constructor
    @SuppressWarnings("unchecked")
    public BankingService() {

        storage = new FileStorage();

        Object savedCustomers =
                storage.loadData("customers.dat");

        Object savedAccounts =
                storage.loadData("accounts.dat");

        Object savedTransactions =
                storage.loadData("transactions.dat");

        customers = savedCustomers == null
                ? new HashMap<>()
                : (Map<String, Customer>) savedCustomers;

        accounts = savedAccounts == null
                ? new HashMap<>()
                : (Map<String, Account>) savedAccounts;

        transactions = savedTransactions == null
                ? new ArrayList<>()
                : (List<Transaction>) savedTransactions;

        // Restore transaction counter
        for (Transaction transaction : transactions) {

            String id = transaction.getTransactionId();

            try {
                int number = Integer.parseInt(
                        id.substring(3)
                );

                if (number >= transactionCounter) {
                    transactionCounter = number + 1;
                }

            } catch (Exception e) {
                // Ignore invalid transaction IDs
            }
        }

        System.out.println("Banking data loaded successfully!");
    }

    // Save all banking information
    private void saveAllData() {

        storage.saveData("customers.dat", customers);

        storage.saveData("accounts.dat", accounts);

        storage.saveData("transactions.dat", transactions);
    }

    // Register customer
    public synchronized void registerCustomer(Customer customer) {

        if (customer == null ||
                customers.containsKey(customer.getCustomerId())) {

            throw new IllegalArgumentException(
                    "Invalid or existing customer."
            );
        }

        customers.put(customer.getCustomerId(), customer);

        saveAllData();

        System.out.println("Customer registered successfully!");
    }

    // Create savings account
    public synchronized void createSavingsAccount(
            String accountNumber,
            String customerId,
            BigDecimal initialBalance) {

        validateNewAccount(
                accountNumber, customerId, initialBalance
        );

        Account account = new SavingsAccount(
                accountNumber,
                customerId,
                initialBalance
        );

        accounts.put(accountNumber, account);

        saveAllData();

        System.out.println("Savings account created successfully!");
    }

    // Create current account
    public synchronized void createCurrentAccount(
            String accountNumber,
            String customerId,
            BigDecimal initialBalance,
            BigDecimal overdraftLimit) {

        validateNewAccount(
                accountNumber, customerId, initialBalance
        );

        if (overdraftLimit == null ||
                overdraftLimit.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Invalid overdraft limit."
            );
        }

        Account account = new CurrentAccount(
                accountNumber,
                customerId,
                initialBalance,
                overdraftLimit
        );

        accounts.put(accountNumber, account);

        saveAllData();

        System.out.println("Current account created successfully!");
    }

    // Validate account creation
    private void validateNewAccount(
            String accountNumber,
            String customerId,
            BigDecimal initialBalance) {

        if (accountNumber == null ||
                accountNumber.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Account number cannot be empty."
            );
        }

        if (customerId == null ||
                !customers.containsKey(customerId)) {

            throw new IllegalArgumentException(
                    "Customer does not exist."
            );
        }

        if (accounts.containsKey(accountNumber)) {

            throw new IllegalArgumentException(
                    "Account already exists."
            );
        }

        if (initialBalance == null ||
                initialBalance.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Invalid initial balance."
            );
        }
    }

    // Deposit money
    public synchronized void deposit(
            String accountNumber,
            BigDecimal amount) {

        Account account = findAccount(accountNumber);

        account.deposit(amount);

        addTransaction(
                accountNumber,
                null,
                Transaction.TransactionType.DEPOSIT,
                amount,
                "Money deposited"
        );

        saveAllData();
    }

    // Withdraw money
    public synchronized void withdraw(
            String accountNumber,
            BigDecimal amount) {

        Account account = findAccount(accountNumber);

        account.withdraw(amount);

        addTransaction(
                accountNumber,
                null,
                Transaction.TransactionType.WITHDRAWAL,
                amount,
                "Money withdrawn"
        );

        saveAllData();
    }

    // Transfer money
    public synchronized void transfer(
            String sourceAccountNumber,
            String targetAccountNumber,
            BigDecimal amount) {

        if (sourceAccountNumber == null ||
                targetAccountNumber == null ||
                sourceAccountNumber.equals(targetAccountNumber)) {

            throw new IllegalArgumentException(
                    "Invalid transfer accounts."
            );
        }

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Transfer amount must be positive."
            );
        }

        Account source = findAccount(sourceAccountNumber);
        Account target = findAccount(targetAccountNumber);

        source.withdraw(amount);
        target.deposit(amount);

        addTransaction(
                sourceAccountNumber,
                targetAccountNumber,
                Transaction.TransactionType.TRANSFER,
                amount,
                "Money transferred to " + targetAccountNumber
        );

        addTransaction(
                targetAccountNumber,
                sourceAccountNumber,
                Transaction.TransactionType.TRANSFER,
                amount,
                "Money received from " + sourceAccountNumber
        );

        saveAllData();

        System.out.println("Money transferred successfully!");
    }

    // NEW: Find account number using customer ID
    public synchronized String getAccountNumberForCustomer(String customerId) {

        for (Account account : accounts.values()) {

            if (account.getCustomerId().equals(customerId)) {

                return account.getAccountNumber();
            }
        }

        return null;
    }

    // Find account
    public synchronized Account findAccount(String accountNumber) {

        Account account = accounts.get(accountNumber);

        if (account == null) {

            throw new IllegalArgumentException(
                    "Account not found!"
            );
        }

        return account;
    }

    // Check balance
    public synchronized BigDecimal checkBalance(
            String accountNumber) {

        return findAccount(accountNumber).getBalance();
    }

    // Add transaction record
    private void addTransaction(
            String accountNumber,
            String targetAccountNumber,
            Transaction.TransactionType type,
            BigDecimal amount,
            String description) {

        String transactionId = "TXN" + transactionCounter++;

        Transaction transaction = new Transaction(
                transactionId,
                accountNumber,
                targetAccountNumber,
                type,
                amount,
                description
        );

        transactions.add(transaction);
    }

    // Display transaction history
    public synchronized void displayTransactionHistory(
            String accountNumber) {

        findAccount(accountNumber);

        boolean found = false;

        for (Transaction transaction : transactions) {

            if (transaction.getAccountNumber().equals(accountNumber)) {

                transaction.displayTransaction();

                found = true;
            }
        }

        if (!found) {
            System.out.println("No transactions found.");
        }
    }

    // Display all customers
    public synchronized void displayAllCustomers() {

        for (Customer customer : customers.values()) {

            customer.displayCustomer();

            System.out.println("----------------------");
        }
    }

    // Display all accounts
    public synchronized void displayAllAccounts() {

        for (Account account : accounts.values()) {

            account.displayAccount();

            System.out.println("----------------------");
        }
    }
}