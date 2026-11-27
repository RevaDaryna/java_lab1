package ua.kpi.comsys.dop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WithdrawalTest {

    @Test
    void createsValidWithdrawal() {
        Withdrawal withdrawal = new Withdrawal("ACC-1", new BigDecimal("20"), "Food");

        assertEquals("ACC-1", withdrawal.accountId());
        assertEquals(new BigDecimal("20"), withdrawal.amount());
        assertEquals("Food", withdrawal.category());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void rejectsInvalidAccountId(String accountId) {
        assertThrows(IllegalArgumentException.class,
                () -> new Withdrawal(accountId, BigDecimal.TEN, "Food"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void rejectsInvalidCategory(String category) {
        assertThrows(IllegalArgumentException.class,
                () -> new Withdrawal("ACC-1", BigDecimal.TEN, category));
    }

    @Test
    void rejectsNullAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> new Withdrawal("ACC-1", null, "Food"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-5"})
    void rejectsNonPositiveAmount(String amount) {
        assertThrows(IllegalArgumentException.class,
                () -> new Withdrawal("ACC-1", new BigDecimal(amount), "Food"));
    }
}
