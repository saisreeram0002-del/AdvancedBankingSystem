package model;

import java.math.BigDecimal;

public class CurrentAccount extends Account {

    private BigDecimal overdraftLimit;

    public CurrentAccount(String accountNumber,
                          String customerId,
                          BigDecimal initialBalance,
                          BigDecimal overdraftLimit) {

        super(accountNumber, customerId, initialBalance);

        if (overdraftLimit == null ||
            overdraftLimit.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                "Invalid overdraft limit."
            );
        }

        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public String getAccountType() {
        return "Current Account";
    }

    public BigDecimal getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    public synchronized void withdraw(BigDecimal amount) {

        if (amount == null ||
            amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                "Invalid withdrawal amount."
            );
        }

        BigDecimal availableBalance =
                getBalance().add(overdraftLimit);

        if (availableBalance.compareTo(amount) < 0) {

            throw new IllegalArgumentException(
                "Overdraft limit exceeded!"
            );
        }

        balance = balance.subtract(amount);

        System.out.println("Withdrawal successful!");
    }
}