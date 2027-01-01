package model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction implements Serializable {

    private static final long serialVersionUID = 1L;

    public enum TransactionType {
        DEPOSIT,
        WITHDRAWAL,
        TRANSFER
    }

    private String transactionId;
    private String accountNumber;
    private String targetAccountNumber;
    private TransactionType transactionType;
    private BigDecimal amount;
    private LocalDateTime dateTime;
    private String description;

    public Transaction(String transactionId,
                       String accountNumber,
                       String targetAccountNumber,
                       TransactionType transactionType,
                       BigDecimal amount,
                       String description) {

        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.targetAccountNumber = targetAccountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.description = description;
        this.dateTime = LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getTargetAccountNumber() {
        return targetAccountNumber;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getDescription() {
        return description;
    }

    public void displayTransaction() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("--------------------------------");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Transaction Type: " + transactionType);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Date: " + dateTime.format(formatter));
        System.out.println("Description: " + description);

        if (targetAccountNumber != null) {
            System.out.println(
                "Target Account: " + targetAccountNumber
            );
        }

        System.out.println("--------------------------------");
    }
}