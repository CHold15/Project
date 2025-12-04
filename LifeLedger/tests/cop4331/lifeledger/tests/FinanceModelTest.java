package cop4331.lifeledger.tests;

import cop4331.lifeledger.model.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class FinanceModelTest {

    @Test
    public void testAddAccountIncreasesTotalBalance() {
        FinanceModel model = new FinanceModel();
        Account a1 = new Account("A1", "Checking", BigDecimal.valueOf(100));
        Account a2 = new Account("A2", "Savings", BigDecimal.valueOf(200));

        model.addAccount(a1);
        model.addAccount(a2);

        assertEquals(BigDecimal.valueOf(300), model.getTotalBalance());
    }

    @Test
    public void testGetSpendingByCategory() {
        FinanceModel model = new FinanceModel();
        Account a1 = new Account("A1", "Checking", BigDecimal.ZERO);
        model.addAccount(a1);

        Category groceries = new Category("Groceries");
        Transaction t1 = new Transaction(LocalDate.of(2025, 1, 10),
                BigDecimal.valueOf(50), TransactionType.EXPENSE, groceries, "Food");
        a1.addTransaction(t1);

        Map<String, BigDecimal> result = model.getSpendingByCategory(YearMonth.of(2025, 1));

        assertEquals(BigDecimal.valueOf(50), result.get("Groceries"));
    }
}
