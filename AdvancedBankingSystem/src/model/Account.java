package model;

import java.io.Serializable;
import java.math.BigDecimal;

public abstract class Account implements Serializable {

    private static final long serialVersionUID = 1L;

    protected String accountNumber;
    protected String customerId;
    protected BigDecimal balance;

    public Account(String accountNumber,
                   String customerId,
                   BigDecimal initialBalance) {

        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public synchronized BigDecimal getBalance() {
        return balance;
    }

    // Deposit money
    public synchronized void deposit(BigDecimal amount) {

        if (amount == null ||
            amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                "Deposit amount must be positive."
            );
        }

        balance = balance.add(amount);

        System.out.println("Deposit successful!");
    }

    // Withdraw money
    public synchronized void withdraw(BigDecimal amount) {

        if (amount == null ||
            amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                "Withdrawal amount must be positive."
            );
        }

        if (balance.compareTo(amount) < 0) {

            throw new IllegalArgumentException(
                "Insufficient balance!"
            );
        }

        balance = balance.subtract(amount);

        System.out.println("Withdrawal successful!");
    }

    // Abstract method
    public abstract String getAccountType();

    // Display account information
    public void displayAccount() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Account Type: " + getAccountType());
        System.out.println("Balance: " + balance);
    }
}