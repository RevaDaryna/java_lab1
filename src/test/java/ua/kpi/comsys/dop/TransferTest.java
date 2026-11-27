package ua.kpi.comsys.dop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransferTest {

    @Test
    void createsValidTransfer() {
        Transfer transfer = new Transfer("ACC-1", "ACC-2", new BigDecimal("75"));

        assertEquals("ACC-1", transfer.fromAccount());
        assertEquals("ACC-2", transfer.toAccount());
        assertEquals(new BigDecimal("75"), transfer.amount());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void rejectsInvalidFromAccount(String fromAccount) {
        assertThrows(IllegalArgumentException.class,
                () -> new Transfer(fromAccount, "ACC-2", BigDecimal.TEN));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void rejectsInvalidToAccount(String toAccount) {
        assertThrows(IllegalArgumentException.class,
                () -> new Transfer("ACC-1", toAccount, BigDecimal.TEN));
    }

    @Test
    void rejectsNullAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transfer("ACC-1", "ACC-2", null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-100"})
    void rejectsNonPositiveAmount(String amount) {
        assertThrows(IllegalArgumentException.class,
                () -> new Transfer("ACC-1", "ACC-2", new BigDecimal(amount)));
    }
}
