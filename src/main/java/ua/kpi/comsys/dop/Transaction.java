package ua.kpi.comsys.dop;

/**
 * Базовий тип фінансової транзакції.
 * Дозволені реалізації: Deposit, Withdrawal та Transfer.
 */
public sealed interface Transaction permits Deposit, Withdrawal, Transfer {
}
