# Лабораторна робота №1 — Data-Oriented Programming

Технології розробки на платформі Java.

Виконала студентка групи ІА-43 Рева Дарина

## Вимоги

- JDK 21 або новіша

## Опис

Модель фінансових транзакцій, побудована за підходом DOP:

- `Transaction` — sealed interface, який дозволяє лише три типи транзакцій;
- `Deposit`, `Withdrawal`, `Transfer` — незмінні records з валідацією в компактних конструкторах;
- `TransactionProcessor` — окремий клас з логікою обробки: switch expression з pattern matching,
  результат формується через Text Blocks.

Усі класи знаходяться в пакеті `ua.kpi.comsys.dop`.

## Варіант

Номер у списку групи: N = 13

V = N mod 3 = 13 mod 3 = **1** — фінансова система транзакцій.


## Запуск тестів

```bash
./gradlew test
```

На Windows (PowerShell):

```powershell
.\gradlew test
```

HTML-звіт з результатами: `build/reports/tests/test/index.html`.

## Що покривають тести

- `DepositTest`, `WithdrawalTest`, `TransferTest` — створення коректних записів
  та `IllegalArgumentException` при `null`, порожніх рядках і сумі ≤ 0;
- `TransactionProcessorTest` — вивід для кожного типу транзакції (усі гілки switch)
  та виняток при `null`.