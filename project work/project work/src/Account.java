public abstract class Account {
    private final String accountNumber;
    private final String holderName;
    private double balance;

    protected Account(String accountNumber, String holderName, double openingBalance) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (holderName == null || holderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }

        this.accountNumber = accountNumber.trim();
        this.holderName = holderName.trim();
        this.balance = openingBalance;
    }

    public final String getAccountNumber() {
        return accountNumber;
    }

    public final String getHolderName() {
        return holderName;
    }

    public final double getBalance() {
        return balance;
    }

    public final void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        balance += amount;
    }

    public final void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new IllegalStateException("Withdrawal exceeds the available balance.");
        }
        balance -= amount;
    }

    public abstract double calculateMonthlyInterest();

    public final void applyMonthlyInterest() {
        balance += calculateMonthlyInterest();
    }

    @Override
    public String toString() {
        return accountNumber + " | " + holderName + " | Balance: " + String.format("%.2f", balance);
    }
}
