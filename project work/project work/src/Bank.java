import java.util.ArrayList;
import java.util.List;

public class Bank {
    private final String name;
    private final List<Account> accounts = new ArrayList<>();

    public Bank(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Bank name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public void addAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }
        for (Account existing : accounts) {
            if (existing.getAccountNumber().equals(account.getAccountNumber())) {
                throw new IllegalArgumentException("Account number already exists.");
            }
        }
        accounts.add(account);
    }

    public Account findAccount(String accountNumber) {
        if (accountNumber == null) {
            return null;
        }
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber.trim())) {
                return account;
            }
        }
        return null;
    }

    public void applyMonthlyInterestToAll() {
        for (Account account : accounts) {
            account.applyMonthlyInterest();
        }
    }

    public void printAccounts() {
        System.out.println(name + " accounts:");
        if (accounts.isEmpty()) {
            System.out.println("No accounts.");
        } else {
            for (Account account : accounts) {
                System.out.println(account);
            }
        }
    }
}
