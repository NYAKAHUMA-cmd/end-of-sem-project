public class SavingsAccount extends Account {
    private static final double INTEREST_RATE = 0.05;

    public SavingsAccount(String accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public double calculateMonthlyInterest() {
        return getBalance() * INTEREST_RATE / 12;
    }
}
