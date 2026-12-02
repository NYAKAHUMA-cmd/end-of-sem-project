import java.util.Scanner;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) {
        Bank bank = new Bank("UCU Community Bank");

        bank.addAccount(new SavingsAccount("S001", "Amina Kato", 1000));
        bank.addAccount(new CurrentAccount("C001", "John Okello", 500));

        boolean running = true;
        while (running) {
            printMenu();
            String choice = INPUT.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        createAccount(bank);
                        break;
                    case "2":
                        changeBalance(bank, true);
                        break;
                    case "3":
                        changeBalance(bank, false);
                        break;
                    case "4":
                        bank.printAccounts();
                        break;
                    case "5":
                        bank.applyMonthlyInterestToAll();
                        System.out.println("Monthly interest applied.");
                        break;
                    case "6":
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException | IllegalStateException exception) {
                System.out.println("Error: " + exception.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1. Create account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. View accounts");
        System.out.println("5. Apply monthly interest");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    private static void createAccount(Bank bank) {
        System.out.print("Account type (1-Savings, 2-Current): ");
        String type = INPUT.nextLine().trim();
        System.out.print("Account number: ");
        String number = INPUT.nextLine();
        System.out.print("Holder name: ");
        String name = INPUT.nextLine();
        System.out.print("Opening balance: ");
        double openingBalance = Double.parseDouble(INPUT.nextLine());

        Account account;
        if ("1".equals(type)) {
            account = new SavingsAccount(number, name, openingBalance);
        } else if ("2".equals(type)) {
            account = new CurrentAccount(number, name, openingBalance);
        } else {
            throw new IllegalArgumentException("Choose Savings or Current account.");
        }

        bank.addAccount(account);
        System.out.println("Account created.");
    }

    private static void changeBalance(Bank bank, boolean deposit) {
        System.out.print("Account number: ");
        Account account = bank.findAccount(INPUT.nextLine());
        if (account == null) {
            throw new IllegalArgumentException("Account not found.");
        }

        System.out.print(deposit ? "Deposit amount: " : "Withdrawal amount: ");
        double amount = Double.parseDouble(INPUT.nextLine());
        if (deposit) {
            account.deposit(amount);
            System.out.println("Deposit successful.");
        } else {
            account.withdraw(amount);
            System.out.println("Withdrawal successful.");
        }
    }
}
