public class Tests {
    public static void main(String[] args) {
        testSavingsInterest();
        testDepositAndWithdrawal();
        testInvalidData();
        testDuplicateAccount();
        testPolymorphism();
        System.out.println("All tests passed.");
    }

    private static void testSavingsInterest() {
        SavingsAccount account = new SavingsAccount("S100", "Test User", 1200);
        account.applyMonthlyInterest();
        assertEquals(1205.0, account.getBalance(), "Savings monthly interest");
    }

    private static void testDepositAndWithdrawal() {
        SavingsAccount account = new SavingsAccount("S101", "Test User", 500);
        account.deposit(200);
        account.withdraw(100);
        assertEquals(600.0, account.getBalance(), "Deposit and withdrawal");

        expectException(IllegalStateException.class, () -> account.withdraw(601));
    }

    private static void testInvalidData() {
        expectException(IllegalArgumentException.class,
                () -> new SavingsAccount("", "Test", 100));
        expectException(IllegalArgumentException.class,
                () -> new SavingsAccount("S102", "Test", -100));

        SavingsAccount account = new SavingsAccount("S103", "Test", 100);
        expectException(IllegalArgumentException.class, () -> account.deposit(-20));
        expectException(IllegalArgumentException.class, () -> account.withdraw(0));
    }

    private static void testDuplicateAccount() {
        Bank bank = new Bank("Test Bank");
        bank.addAccount(new SavingsAccount("S104", "One", 100));
        expectException(IllegalArgumentException.class,
                () -> bank.addAccount(new CurrentAccount("S104", "Two", 200)));
    }

    private static void testPolymorphism() {
        Bank bank = new Bank("Test Bank");
        Account savings = new SavingsAccount("S105", "One", 1200);
        Account current = new CurrentAccount("C105", "Two", 300);

        assertEquals(5.0, savings.calculateMonthlyInterest(), "Savings polymorphism");
        assertEquals(0.0, current.calculateMonthlyInterest(), "Current polymorphism");
        bank.addAccount(savings);
        bank.addAccount(current);
        bank.applyMonthlyInterestToAll();
    }

    private static void assertEquals(double expected, double actual, String testName) {
        if (Math.abs(expected - actual) > 0.0001) {
            throw new AssertionError(testName + ": expected " + expected + " but got " + actual);
        }
    }

    private static void expectException(Class<? extends Throwable> type, Runnable action) {
        try {
            action.run();
            throw new AssertionError("Expected " + type.getSimpleName());
        } catch (Throwable exception) {
            if (!type.isInstance(exception)) {
                throw new AssertionError("Wrong exception type", exception);
            }
        }
    }
}
