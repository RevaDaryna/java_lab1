package ua.kpi.comsys.dop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransactionProcessorTest {

    private TransactionProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new TransactionProcessor();
    }

    @Test
    void throwsOnNullTransaction() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> processor.process(null));

        assertEquals("Transaction cannot be null", ex.getMessage());
    }

    @Test
    void processesDeposit() {
        Transaction deposit = new Deposit("ACC-1", new BigDecimal("100.50"));

        String expected = """
                Transaction Type: DEPOSIT
                Account: ACC-1
                Amount: USD 100.50""";

        assertEquals(expected, processor.process(deposit));
    }

    @Test
    void processesWithdrawal() {
        Transaction withdrawal = new Withdrawal("ACC-2", new BigDecimal("25"), "Groceries");

        String expected = """
                Transaction Type: WITHDRAWAL
                Account: ACC-2
                Category: Groceries
                Amount: USD 25""";

        assertEquals(expected, processor.process(withdrawal));
    }

    @Test
    void processesTransfer() {
        Transaction transfer = new Transfer("ACC-1", "ACC-3", new BigDecimal("999.99"));

        String expected = """
                Transaction Type: TRANSFER
                From: ACC-1
                To: ACC-3
                Amount: USD 999.99""";

        assertEquals(expected, processor.process(transfer));
    }

    @Test
    void printsAmountWithoutScientificNotation() {
        Transaction deposit = new Deposit("ACC-1", new BigDecimal("1E+3"));

        String expected = """
                Transaction Type: DEPOSIT
                Account: ACC-1
                Amount: USD 1000""";

        assertEquals(expected, processor.process(deposit));
    }
}
