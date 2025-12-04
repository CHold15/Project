package cop4331.lifeledger.model;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Central model that stores accounts, budgets, and reminders.
 *
 * Acts as the Subject in the Observer pattern.
 */
public class FinanceModel {

    private final List<Account> accounts;
    private final List<ModelObserver> observers;

    public FinanceModel() {
        this.accounts = new ArrayList<>();
        this.observers = new ArrayList<>();
    }

    public List<Account> getAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    public void addObserver(ModelObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(ModelObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (ModelObserver observer : observers) {
            observer.modelChanged();
        }
    }

    /**
     * Adds an account to the system.
     *
     * @pre account != null
     * @post getAccounts().contains(account)
     */
    public void addAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account must not be null.");
        }
        accounts.add(account);
        notifyObservers();
    }

    /**
     * Convenience method to compute total balance.
     */
    public BigDecimal getTotalBalance() {
        BigDecimal total = BigDecimal.ZERO;
        for (Account a : accounts) {
            total = total.add(a.getBalance());
        }
        return total;
    }

    /**
     * Returns simple spending by category across all accounts.
     */
    public Map<String, BigDecimal> getSpendingByCategory(YearMonth month) {
        Map<String, BigDecimal> result = new HashMap<>();
        for (Account account : accounts) {
            for (Transaction t : account.getTransactions()) {
                if (t.getType() == TransactionType.EXPENSE
                    && YearMonth.from(t.getDate()).equals(month)) {

                    String cat = t.getCategory().getName();
                    result.putIfAbsent(cat, BigDecimal.ZERO);
                    result.put(cat, result.get(cat).add(t.getAmount()));
                }
            }
        }
        return result;
    }
}
