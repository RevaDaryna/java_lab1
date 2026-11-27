package ua.kpi.comsys.dop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DepositTest {

    @Test
    void createsValidDeposit() {
        Deposit deposit = new Deposit("ACC-1", new BigDecimal("100.50"));

        assertEquals("ACC-1", deposit.accountId());
        assertEquals(new BigDecimal("100.50"), deposit.amount());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    void rejectsInvalidAccountId(String accountId) {
        assertThrows(IllegalArgumentException.class,
                () -> new Deposit(accountId, BigDecimal.TEN));
    }

    @Test
    void rejectsNullAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> new Deposit("ACC-1", null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "0.00", "-1", "-0.01"})
    void rejectsNonPositiveAmount(String amount) {
        assertThrows(IllegalArgumentException.class,
                () -> new Deposit("ACC-1", new BigDecimal(amount)));
    }
}
