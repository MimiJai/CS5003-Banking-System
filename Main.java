import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Console user interface for the Banking System (Functionality F6).
 * Run this class to start the program.
 *
 * Each menu option calls one method in BankSystem, so every required
 * functionality (F1 to F5) can be tested and screenshotted from here.
 */
public class Main {

    private static final String DATA_FILE = "accounts.txt";

    private static final BankSystem bank = new BankSystem();
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== CS5003 Banking System ===");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            System.out.println();

            // try/catch here means one bad action (e.g. withdrawing too much)
            // shows an error message instead of crashing the whole program.
            try {
                switch (choice) {
                    case 1 -> createAccount();
                    case 2 -> displayAllAccounts();
                    case 3 -> deleteAccount();
                    case 4 -> deposit();
                    case 5 -> withdraw();
                    case 6 -> displaySortedActivities();
                    case 7 -> saveToFile();
                    case 8 -> loadFromFile();
                    case 0 -> {
                        running = false;
                        System.out.println("Goodbye!");
                    }
                    default -> System.out.println("Invalid choice. Please enter a number from the menu.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }
        input.close();
    }

    private static void printMenu() {
        System.out.println("------------------------------------------");
        System.out.println("1. Create a new account");
        System.out.println("2. Display all accounts");
        System.out.println("3. Delete an account");
        System.out.println("4. Deposit");
        System.out.println("5. Withdraw");
        System.out.println("6. Show last 4 activities sorted by amount");
        System.out.println("7. Save accounts to file");
        System.out.println("8. Load accounts from file");
        System.out.println("0. Exit");
        System.out.println("------------------------------------------");
    }

    // F1. Create a new account and add it to the system
    private static void createAccount() {
        String number = readText("Account number: ");
        String name = readText("Account holder name: ");
        LocalDate openingDate = readDate("Opening date (yyyy-mm-dd, or press Enter for today): ");
        double balance = readNonNegativeAmount("Opening balance: ");

        bank.addAccount(new Account(number, name, openingDate, balance));
        System.out.println("Account " + number + " created successfully.");
    }

    // F2. Display a list of the existing accounts with their general details
    private static void displayAllAccounts() {
        List<Account> accounts = bank.getAllAccounts();
        if (accounts.isEmpty()) {
            System.out.println("There are no accounts in the system.");
            return;
        }
        System.out.println("Accounts in the system (" + accounts.size() + "):");
        for (Account account : accounts) {
            System.out.println(account);
        }
    }

    // F3. Delete an account given the account number (uses the linear search)
    private static void deleteAccount() {
        String number = readText("Account number to delete: ");
        if (bank.deleteAccountByNumber(number)) {
            System.out.println("Account " + number + " deleted.");
        } else {
            System.out.println("No account found with number " + number + ".");
        }
    }

    // F4. Update the system in response to a deposit
    private static void deposit() {
        String number = readText("Account number: ");
        double amount = readNonNegativeAmount("Deposit amount: ");
        LocalDate date = readDate("Transaction date (yyyy-mm-dd, or press Enter for today): ");

        bank.depositToAccount(number, amount, date);
        printBalance(number);
    }

    // F4. Update the system in response to a withdrawal
    private static void withdraw() {
        String number = readText("Account number: ");
        double amount = readNonNegativeAmount("Withdrawal amount: ");
        LocalDate date = readDate("Transaction date (yyyy-mm-dd, or press Enter for today): ");

        bank.withdrawFromAccount(number, amount, date);
        printBalance(number);
    }

    // F5. Show the last four activities sorted by amount (uses the selection sort)
    private static void displaySortedActivities() {
        String number = readText("Account number: ");
        int order = readInt("Sort order - 1 for ascending, 2 for descending: ");
        boolean ascending = (order != 2);

        Activity[] sorted = bank.getSortedActivitiesByAmount(number, ascending);
        if (sorted.length == 0) {
            System.out.println("This account has no activities yet.");
            return;
        }
        System.out.println("Last " + sorted.length + " activities for account " + number
                + " sorted by amount (" + (ascending ? "ascending" : "descending") + "):");
        for (Activity activity : sorted) {
            System.out.println("  " + activity);
        }
    }

    // Additional feature: save all accounts to a text file
    private static void saveToFile() {
        try {
            FileStorage.save(bank, DATA_FILE);
            System.out.println("Saved " + bank.getAllAccounts().size() + " account(s) to " + DATA_FILE);
        } catch (java.io.IOException e) {
            System.out.println("Could not save the file: " + e.getMessage());
        }
    }

    // Additional feature: load accounts from the text file
    private static void loadFromFile() {
        try {
            int count = FileStorage.load(bank, DATA_FILE);
            System.out.println("Loaded " + count + " account(s) from " + DATA_FILE);
        } catch (java.io.IOException e) {
            System.out.println("Could not read the file: " + e.getMessage());
        }
    }

    private static void printBalance(String accountNumber) {
        Account account = bank.findAccountByNumber(accountNumber);
        System.out.printf("Done. New balance for %s: %.2f%n", accountNumber, account.getCurrentBalance());
    }

    // ---------- Input helpers (data validation) ----------

    // Keeps asking until the user types some text.
    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            if (!text.isEmpty() && !text.contains(FileStorage.SEPARATOR)) {
                return text;
            }
            System.out.println("Please enter a value (the character '" + FileStorage.SEPARATOR + "' is not allowed).");
        }
    }

    // Keeps asking until the user types a whole number.
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("'" + text + "' is not a whole number. Please try again.");
            }
        }
    }

    // Keeps asking until the user types a number that is not negative.
    // This is how negative balances and transaction amounts are rejected.
    private static double readNonNegativeAmount(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            try {
                double amount = Double.parseDouble(text);
                if (amount < 0) {
                    System.out.println("The amount cannot be negative. Please try again.");
                } else {
                    return amount;
                }
            } catch (NumberFormatException e) {
                System.out.println("'" + text + "' is not a valid amount. Please try again.");
            }
        }
    }

    // Keeps asking until the user types a valid date. Empty input means today.
    private static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            if (text.isEmpty()) {
                return LocalDate.now();
            }
            try {
                return LocalDate.parse(text);
            } catch (DateTimeParseException e) {
                System.out.println("Please use the format yyyy-mm-dd, for example 2026-12-15.");
            }
        }
    }
}
