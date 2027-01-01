package service;

import model.Account;
import model.SavingsAccount;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class InterestService {

    private static final BigDecimal ANNUAL_RATE =
            new BigDecimal("0.04");

    private static final int DAYS_IN_YEAR = 365;

    // Calculate annual interest
    public BigDecimal calculateAnnualInterest(Account account) {

        validateAccount(account);

        return account.getBalance()
                .multiply(ANNUAL_RATE)
                .setScale(2, RoundingMode.HALF_UP);
    }

    // Calculate monthly interest
    public BigDecimal calculateMonthlyInterest(Account account) {

        BigDecimal annualInterest =
                calculateAnnualInterest(account);

        return annualInterest
                .divide(new BigDecimal("12"), 2,
                        RoundingMode.HALF_UP);
    }

    // Calculate interest for a specific number of days
    public BigDecimal calculateDailyInterest(
            Account account, int numberOfDays) {

        validateAccount(account);

        if (numberOfDays <= 0) {
            throw new IllegalArgumentException(
                    "Number of days must be positive."
            );
        }

        return account.getBalance()
                .multiply(ANNUAL_RATE)
                .multiply(BigDecimal.valueOf(numberOfDays))
                .divide(BigDecimal.valueOf(DAYS_IN_YEAR),
                        2, RoundingMode.HALF_UP);
    }

    // Calculate interest between two dates
    public BigDecimal calculatePeriodInterest(
            Account account,
            LocalDate startDate,
            LocalDate endDate) {

        validateAccount(account);

        if (startDate == null || endDate == null ||
                endDate.isBefore(startDate)) {

            throw new IllegalArgumentException(
                    "Invalid date period."
            );
        }

        long days = java.time.temporal.ChronoUnit.DAYS
                .between(startDate, endDate);

        return calculateDailyInterest(account, (int) days);
    }

    // Validate account
    private void validateAccount(Account account) {

        if (!(account instanceof SavingsAccount)) {

            throw new IllegalArgumentException(
                    "Interest is available only for savings accounts."
            );
        }
    }

    // Display interest details
    public void displayInterest(Account account) {

        System.out.println("========== INTEREST DETAILS ==========");

        System.out.println(
                "Annual Interest: Rs. "
                        + calculateAnnualInterest(account)
        );

        System.out.println(
                "Monthly Interest: Rs. "
                        + calculateMonthlyInterest(account)
        );

        System.out.println("=======================================");
    }
}