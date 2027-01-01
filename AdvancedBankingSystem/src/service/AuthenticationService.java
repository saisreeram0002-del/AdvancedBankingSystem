package service;

import model.Customer;
import storage.FileStorage;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

public class AuthenticationService {

    private Map<String, String> userPasswords;
    private Map<String, Integer> loginAttempts;

    private static final int MAX_ATTEMPTS = 3;
    private static final int ITERATIONS = 120000;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    private BankingService bankingService;
    private FileStorage storage;

    public AuthenticationService(BankingService bankingService) {

        this.bankingService = bankingService;
        this.storage = new FileStorage();

        this.loginAttempts = new HashMap<>();

        Object savedData = storage.loadData("credentials.dat");

        if (savedData != null) {
            this.userPasswords = (Map<String, String>) savedData;
        } else {
            this.userPasswords = new HashMap<>();
        }

        System.out.println("Authentication data loaded successfully!");
    }

    // Generate secure password hash
    private String hashPassword(String password) {

        try {
            byte[] salt = new byte[SALT_LENGTH];
            SecureRandom random = new SecureRandom();
            random.nextBytes(salt);

            PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt,
                ITERATIONS,
                KEY_LENGTH
            );

            SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            spec.clearPassword();

            return Base64.getEncoder().encodeToString(salt)
                + ":"
                + Base64.getEncoder().encodeToString(hash);

        } catch (Exception e) {
            throw new RuntimeException("Password hashing failed!", e);
        }
    }

    // Verify password
    private boolean verifyPassword(String password, String storedValue) {

        try {
            String[] parts = storedValue.split(":");

            byte[] salt = Base64.getDecoder().decode(parts[0]);
            byte[] originalHash = Base64.getDecoder().decode(parts[1]);

            PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt,
                ITERATIONS,
                KEY_LENGTH
            );

            SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] newHash = factory.generateSecret(spec).getEncoded();

            spec.clearPassword();

            return MessageDigest.isEqual(originalHash, newHash);

        } catch (Exception e) {
            return false;
        }
    }

    // Register customer
    public void register(
            String customerId,
            String name,
            String phone,
            String email,
            String password) {

        if (customerId == null || customerId.trim().isEmpty()
                || password == null || password.length() < 8) {

            throw new IllegalArgumentException(
                "Invalid customer ID or password. Password must contain at least 8 characters."
            );
        }

        if (userPasswords.containsKey(customerId)) {
            throw new IllegalArgumentException(
                "Customer already registered!"
            );
        }

        Customer customer = new Customer(
            customerId,
            name,
            phone,
            email
        );

        bankingService.registerCustomer(customer);

        String passwordHash = hashPassword(password);

        userPasswords.put(customerId, passwordHash);
        loginAttempts.put(customerId, 0);

        storage.saveData("credentials.dat", userPasswords);

        System.out.println("Registration completed successfully!");
    }

    // Customer login
    public boolean login(String customerId, String password) {

        if (!userPasswords.containsKey(customerId)) {
            System.out.println("Customer not found!");
            return false;
        }

        int attempts = loginAttempts.getOrDefault(customerId, 0);

        if (attempts >= MAX_ATTEMPTS) {
            System.out.println("Account temporarily locked!");
            return false;
        }

        if (verifyPassword(password, userPasswords.get(customerId))) {

            loginAttempts.put(customerId, 0);

            System.out.println("Login successful!");
            return true;
        }

        attempts++;

        loginAttempts.put(customerId, attempts);

        System.out.println("Incorrect password!");

        System.out.println(
            "Remaining attempts: " + (MAX_ATTEMPTS - attempts)
        );

        return false;
    }

    // Logout
    public void logout() {
        System.out.println("Logged out successfully!");
    }
}