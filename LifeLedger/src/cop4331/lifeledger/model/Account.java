package cop4331.lifeledger.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a financial account with a name, type, and running balance.
 *
 * @author Team LifeLedger
 */
public class Account {

    private final String name;
    private final String type;
    private BigDecimal balance;
    private final List<Transaction> transactions;

    /**
     * Creates a new account.
     *
     * @param name non-empty account name
     * @param type account type (e.g., Checking, Savings)
     * @param initialBalance starting balance, must not be null
     * @throws IllegalArgumentException if name is null/empty or initialBalance is null
     *
     * @pre name != null && !name.isBlank()
     * @pre initialBalance != null
     * @post getName().equals(name)
     * @post getBalance().equals(initialBalance)
     */
    public Account(String name, String type, BigDecimal initialBalance) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Account name must not be empty.");
        }
        if (initialBalance == null) {
            throw new IllegalArgumentException("Initial balance must not be null.");
        }
        this.name = name;
        this.type = type;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    /**
     * Adds a transaction and updates the balance.
     *
     * @param transaction must not be null
     * @throws IllegalArgumentException if transaction is null
     *
     * @pre transaction != null
     * @post getTransactions().contains(transaction)
     */
    public void addTransaction(Transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction must not be null.");
        }
        transactions.add(transaction);
        if (transaction.getType() == TransactionType.INCOME) {
            balance = balance.add(transaction.getAmount());
        } else {
            balance = balance.subtract(transaction.getAmount());
        }
    }
}
