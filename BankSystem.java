import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BankSystem {
    private final List<Account> accounts;

    public BankSystem() {
        this.accounts = new ArrayList<>();
    }

    // 1. Add a new account
    public void addAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }
        if (findAccountIndexByNumber(account.getAccountNumber()) != -1) {
            throw new IllegalArgumentException("An account with this number already exists.");
        }
        accounts.add(account);
    }

    // 2. Display general details of all accounts
    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts);
    }

    // Custom Search Algorithm: Linear search by account number (returns index or -1)
    public int findAccountIndexByNumber(String accountNumber) {
        if (accountNumber == null) {
            return -1;
        }
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getAccountNumber().equals(accountNumber)) {
                return i;
            }
        }
        return -1;
    }

    public Account findAccountByNumber(String accountNumber) {
        int index = findAccountIndexByNumber(accountNumber);
        return index == -1 ? null : accounts.get(index);
    }

    // 3. Delete an existing account by account number
    public boolean deleteAccountByNumber(String accountNumber) {
        int index = findAccountIndexByNumber(accountNumber);
        if (index == -1) {
            return false;
        }
        accounts.remove(index);
        return true;
    }

    // 4. Deposit or withdraw from an account (updates balance + last 4 activities)
    public void depositToAccount(String accountNumber, double amount, LocalDate date) {
        Account account = findAccountByNumber(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found: " + accountNumber);
        }
        account.deposit(amount, date);
    }

    public void withdrawFromAccount(String accountNumber, double amount, LocalDate date) {
        Account account = findAccountByNumber(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found: " + accountNumber);
        }
        account.withdraw(amount, date);
    }

    // 5. Custom Sorting Algorithm: Selection sort on an account's last 4 activities by amount
    public Activity[] getSortedActivitiesByAmount(String accountNumber, boolean ascending) {
        Account account = findAccountByNumber(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found: " + accountNumber);
        }

        Activity[] original = account.getLastFourActivities();
        Activity[] sorted = new Activity[original.length];
        for (int i = 0; i < original.length; i++) {
            sorted[i] = original[i];
        }

        for (int i = 0; i < sorted.length - 1; i++) {
            int targetIndex = i;
            for (int j = i + 1; j < sorted.length; j++) {
                double currentAmt = sorted[j].getTransactionAmount();
                double targetAmt = sorted[targetIndex].getTransactionAmount();
                boolean shouldSwap = ascending ? (currentAmt < targetAmt) : (currentAmt > targetAmt);
                if (shouldSwap) {
                    targetIndex = j;
                }
            }
            if (targetIndex != i) {
                Activity temp = sorted[i];
                sorted[i] = sorted[targetIndex];
                sorted[targetIndex] = temp;
            }
        }

        return sorted;
    }
}