package model;

import java.math.BigDecimal;

public class SavingsAccount extends Account {

    private static final BigDecimal INTEREST_RATE =
            new BigDecimal("0.04");

    public SavingsAccount(String accountNumber,
                          String customerId,
                          BigDecimal initialBalance) {

        super(accountNumber, customerId, initialBalance);
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }

    public BigDecimal calculateInterest() {

        return getBalance().multiply(INTEREST_RATE);
    }
}