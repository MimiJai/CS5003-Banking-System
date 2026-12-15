import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.regex.Pattern;

/**
 * Additional feature: saves the accounts to a text file and loads them back.
 *
 * File format (one record per line, fields separated by '|'):
 *   A|accountNumber|holderName|openingDate|balance      an account
 *   T|transactionType|amount|date                      an activity of the account above it
 */
public class FileStorage {

    public static final String SEPARATOR = "|";

    // Writes every account and its last four activities to the file.
    public static void save(BankSystem bank, String fileName) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(fileName))) {
            for (Account account : bank.getAllAccounts()) {
                out.println("A" + SEPARATOR + account.getAccountNumber()
                        + SEPARATOR + account.getAccountHolderName()
                        + SEPARATOR + account.getOpeningDate()
                        + SEPARATOR + account.getCurrentBalance());
                for (Activity activity : account.getLastFourActivities()) {
                    out.println("T" + SEPARATOR + activity.getTransactionType()
                            + SEPARATOR + activity.getTransactionAmount()
                            + SEPARATOR + activity.getTransactionDate());
                }
            }
        }
    }

    // Reads the file and adds its accounts to the bank.
    // Accounts whose number already exists in the bank are skipped.
    // Returns how many accounts were added.
    public static int load(BankSystem bank, String fileName) throws IOException {
        int added = 0;
        Account current = null; // the account that following "T" lines belong to

        try (BufferedReader in = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = in.readLine()) != null) {
                String[] parts = line.split(Pattern.quote(SEPARATOR));
                try {
                    if (parts[0].equals("A") && parts.length == 5) {
                        current = new Account(parts[1], parts[2],
                                LocalDate.parse(parts[3]), Double.parseDouble(parts[4]));
                        bank.addAccount(current);
                        added++;
                    } else if (parts[0].equals("T") && parts.length == 4 && current != null) {
                        current.restoreActivity(new Activity(parts[1],
                                Double.parseDouble(parts[2]), LocalDate.parse(parts[3])));
                    }
                } catch (RuntimeException e) {
                    // Bad line or duplicate account: skip it (and its activities)
                    System.out.println("Skipped line: " + line + " (" + e.getMessage() + ")");
                    if (parts[0].equals("A")) {
                        current = null;
                    }
                }
            }
        }
        return added;
    }
}
