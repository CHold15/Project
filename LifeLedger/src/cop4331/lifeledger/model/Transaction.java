package cop4331.lifeledger.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Represents an immutable transaction.
 */
public class Transaction {

    private final LocalDate date;
    private final BigDecimal amount;
    private final TransactionType type;
    private final Category category;
    private final String description;

    /**
     * @pre date != null
     * @pre amount != null && amount.compareTo(BigDecimal.ZERO) > 0
     * @pre type != null
     * @pre category != null
     */
    public Transaction(LocalDate date, BigDecimal amount, TransactionType type,
                       Category category, String description) {
        if (date == null || amount == null || type == null || category == null) {
            throw new IllegalArgumentException("Transaction fields must not be null.");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
        this.date = date;
        this.amount = amount;
        this.type = type;
        this.category = category;
        this.description = description == null ? "" : description;
    }

    public LocalDate getDate() {
        return date;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public Category getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }
}
