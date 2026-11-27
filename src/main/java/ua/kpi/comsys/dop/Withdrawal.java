package ua.kpi.comsys.dop;
import java.math.BigDecimal;

/**
 * Зняття коштів з рахунку за певною категорією.
 */
public record Withdrawal(String accountId, BigDecimal amount, String category) implements Transaction {
}
