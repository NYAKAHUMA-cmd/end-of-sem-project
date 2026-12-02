public class CurrentAccount extends Account {
    public CurrentAccount(String accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public double calculateMonthlyInterest() {
        return 0.0;
    }
}
