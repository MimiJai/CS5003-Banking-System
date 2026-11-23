import java.time.LocalDate;

public class Account {
    private final String accountNumber;
    private final String accountHolderName;
    private final LocalDate openingDate;
    private double currentBalance;
    private final ActivityHistory activityHistory;

    public Account(String accountNumber, String accountHolderName, LocalDate openingDate, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (accountHolderName == null || accountHolderName.isBlank()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }
        if (openingDate == null) {
            throw new IllegalArgumentException("Opening date cannot be null.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.openingDate = openingDate;
        this.currentBalance = initialBalance;
        this.activityHistory = new ActivityHistory();
    }

    public void deposit(double amount, LocalDate date) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        currentBalance += amount;
        activityHistory.addActivity(new Activity("Deposit", amount, date));
    }

    public void withdraw(double amount, LocalDate date) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (currentBalance - amount < 0) {
            throw new IllegalArgumentException("Insufficient funds: balance cannot become negative.");
        }
        currentBalance -= amount;
        activityHistory.addActivity(new Activity("Withdrawal", amount, date));
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public double getCurrentBalance() {
        return currentBalance;
    }

    public Activity[] getLastFourActivities() {
        return activityHistory.getRecentActivities();
    }

    @Override
    public String toString() {
        return String.format(
            "Account No: %s | Holder: %s | Opened: %s | Balance: %.2f",
            accountNumber, accountHolderName, openingDate, currentBalance
        );
    }
}