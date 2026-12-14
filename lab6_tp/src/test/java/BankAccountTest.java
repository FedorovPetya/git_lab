import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

//Юнит-тесты BankAccount, проверяет корректность работы с аккаунтом
class BankAccountTest {

    private static final double E = 1e-9;

    @Test
    @DisplayName("Счёт создаётся с заданным номером и балансом")
    void createsAccountWithGivenBalance() {
        BankAccount account = new BankAccount("Аккаунт 1", 100.0);

        assertEquals("Аккаунт 1", account.getAccountNumber());
        assertEquals(100.0, account.getBalance(), E);
    }

    @Test
    @DisplayName("Без начального баланса счёт нулевой")
    void createsAccountWithZeroBalanceByDefault() {
        BankAccount account = new BankAccount("Аккаунт 1");

        assertEquals(0.0, account.getBalance(), E);
    }

    @Test
    @DisplayName("Нулевой начальный баланс допустим")
    void allowsExplicitZeroBalance() {
        BankAccount account = new BankAccount("Аккаунт 1", 0.0);

        assertEquals(0.0, account.getBalance(), E);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.01, -100, Double.NaN, Double.POSITIVE_INFINITY})
    @DisplayName("Некорректный начальный баланс запрещён")
    void rejectsInvalidInitialBalance(double balance) {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new BankAccount("Аккаунт 1", balance));

        assertEquals("Баланс не может быть отрицательным числом", e.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    @DisplayName("Пустой номер счёта запрещён")
    void rejectsBlankAccountNumber(String number) {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount(number, 10.0));
    }

    @Test
    @DisplayName("Номер счёта null запрещён")
    void rejectsNullAccountNumber() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount(null, 10.0));
    }

    @Test
    @DisplayName("Пополнение увеличивает баланс")
    void depositIncreasesBalance() {
        BankAccount account = new BankAccount("Аккаунт 1", 100.0);

        account.deposit(50.5);

        assertEquals(150.5, account.getBalance(), E);
    }

    @Test
    @DisplayName("Несколько пополнений суммируются")
    void depositsAccumulate() {
        BankAccount account = new BankAccount("Аккаунт 1");

        account.deposit(10);
        account.deposit(20);
        account.deposit(30);

        assertEquals(60.0, account.getBalance(), E);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, -1, -0.01, Double.NaN, Double.POSITIVE_INFINITY})
    @DisplayName("Пополнение на некорректную сумму запрещено и не меняет баланс")
    void depositRejectsInvalidAmount(double amount) {
        BankAccount account = new BankAccount("Аккаунт 1", 100.0);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> account.deposit(amount));

        assertEquals("Сумма должна быть положительной", e.getMessage());
        assertEquals(100.0, account.getBalance(), E);
    }

    @Test
    @DisplayName("Снятие меньше баланса уменьшает баланс")
    void withdrawDecreasesBalance() {
        BankAccount account = new BankAccount("Аккаунт 1", 100.0);

        account.withdraw(30.0);

        assertEquals(70.0, account.getBalance(), E);
    }

    @Test
    @DisplayName("Можно снять ровно весь баланс (граничное значение)")
    void withdrawAllowsExactBalance() {
        BankAccount account = new BankAccount("Аккаунт 1", 100.0);

        account.withdraw(100.0);

        assertEquals(0.0, account.getBalance(), E);
    }

    @Test
    @DisplayName("Нельзя снять больше баланса, баланс не меняется")
    void withdrawRejectsAmountAboveBalance() {
        BankAccount account = new BankAccount("Аккаунт 1", 100.0);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(100.01));

        assertEquals("Insufficient funds", e.getMessage());
        assertEquals(100.0, account.getBalance(), E);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, -1, -0.01, Double.NaN, Double.POSITIVE_INFINITY})
    @DisplayName("Снятие некорректной суммы запрещено и не меняет баланс")
    void withdrawRejectsInvalidAmount(double amount) {
        BankAccount account = new BankAccount("Аккаунт 1", 100.0);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(amount));

        assertEquals("Сумма должна быть положительной", e.getMessage());
        assertEquals(100.0, account.getBalance(), E);
    }

    @Test
    @DisplayName("Снятие с пустого счёта запрещено")
    void withdrawFromEmptyAccountFails() {
        BankAccount account = new BankAccount("Аккаунт 1");

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(1.0));

        assertEquals("Insufficient funds", e.getMessage());
    }

    @Test
    @DisplayName("Баланс после нескольких операций посчитан верно")
    void balanceAfterSequenceOfOperations() {
        BankAccount account = new BankAccount("Аккаунт 1", 100.0);

        account.deposit(50.0);
        account.withdraw(70.0);
        account.deposit(20.0);
        account.withdraw(100.0);

        assertEquals(0.0, account.getBalance(), E);
    }
}