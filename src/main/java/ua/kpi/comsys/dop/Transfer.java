package ua.kpi.comsys.dop;
import java.math.BigDecimal;

/**
 * Переказ коштів між двома рахунками.
 */
public record Transfer(String fromAccount, String toAccount, BigDecimal amount) implements Transaction {
}
