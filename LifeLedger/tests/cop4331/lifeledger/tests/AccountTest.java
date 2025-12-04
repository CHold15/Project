package cop4331.lifeledger.tests;

import cop4331.lifeledger.model.Account;
import cop4331.lifeledger.model.Category;
import cop4331.lifeledger.model.Transaction;
import cop4331.lifeledger.model.TransactionType;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    @Test
    public void testInitialBalanceIsSet() {
        Account account = new Account("Checking", "Checking", BigDecimal.valueOf(100));
        assertEquals(BigDecimal.valueOf(100), account.getBalance());
    }

    @Test
    public void testAddIncomeUpdatesBalance() {
        Account account = new Account("Checking", "Checking", BigDecimal.ZERO);
        Transaction t = new Transaction(LocalDate.now(), BigDecimal.valueOf(50),
                TransactionType.INCOME, new Category("Salary"), "Paycheck");

        account.addTransaction(t);

        assertEquals(BigDecimal.valueOf(50), account.getBalance());
        assertEquals(1, account.getTransactions().size());
    }

    @Test
    public void testAddExpenseUpdatesBalance() {
        Account account = new Account("Checking", "Checking", BigDecimal.valueOf(100));
        Transaction t = new Transaction(LocalDate.now(), BigDecimal.valueOf(40),
                TransactionType.EXPENSE, new Category("Groceries"), "Food");

        account.addTransaction(t);

        assertEquals(BigDecimal.valueOf(60), account.getBalance());
    }
}
