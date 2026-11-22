import java.time.LocalDate;

public class Activity {
    private final String transactionType;
    private final double transactionAmount;
    private final LocalDate transactionDate;

    public Activity(String transactionType, double transactionAmount, LocalDate transactionDate) {
        if (transactionType == null || transactionType.isBlank()) {
            throw new IllegalArgumentException("Transaction type cannot be empty.");
        }
        if (transactionAmount < 0) {
            throw new IllegalArgumentException("Transaction amount cannot be negative.");
        }
        if (transactionDate == null) {
            throw new IllegalArgumentException("Transaction date cannot be null.");
        }

        this.transactionType = transactionType;
        this.transactionAmount = transactionAmount;
        this.transactionDate = transactionDate;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getTransactionAmount() {
        return transactionAmount;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: %.2f", transactionDate, transactionType, transactionAmount);
    }
}
EOF