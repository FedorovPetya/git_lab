import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

//Юнит-тесты TransferService, проверяет корректность переводов
class TransferServiceTest {

    private static final double E = 1e-9;

    private AccountRepository repository;
    private NotificationService notifier;
    private TransferService service;
    private BankAccount from;
    private BankAccount to;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(AccountRepository.class);
        notifier = Mockito.mock(NotificationService.class);
        service = new TransferService(repository, notifier);

        from = new BankAccount("Аккаунт 1", 500.0);
        to = new BankAccount("Аккаунт 2", 100.0);
        when(repository.findByNumber("Аккаунт 1")).thenReturn(from);
        when(repository.findByNumber("Аккаунт 2")).thenReturn(to);
    }

    @Test
    @DisplayName("Перевод списывает деньги с одного счёта и зачисляет на другой")
    void transferMovesMoney() {
        service.transfer("Аккаунт 1", "Аккаунт 2", 200.0);

        assertEquals(300.0, from.getBalance(), E);
        assertEquals(300.0, to.getBalance(), E);
    }

    @Test
    @DisplayName("Оба счёта запрашиваются из хранилища по одному разу")
    void transferLooksUpBothAccountsOnce() {
        service.transfer("Аккаунт 1", "Аккаунт 2", 200.0);

        verify(repository, times(1)).findByNumber("Аккаунт 1");
        verify(repository, times(1)).findByNumber("Аккаунт 2");
    }

    @Test
    @DisplayName("После перевода оба счёта сохраняются")
    void transferSavesBothAccounts() {
        service.transfer("Аккаунт 1", "Аккаунт 2", 200.0);

        verify(repository).save(from);
        verify(repository).save(to);
    }

    @Test
    @DisplayName("После перевода уведомляются обе стороны")
    void transferNotifiesBothParties() {
        service.transfer("Аккаунт 1", "Аккаунт 2", 200.0);

        verify(notifier).send("Аккаунт 1", "Списано: 200.0");
        verify(notifier).send("Аккаунт 2", "Получено: 200.0");
    }

    @Test
    @DisplayName("Нельзя перевести больше, чем есть на счёте: ничего не сохраняется и не отправляется")
    void transferFailsOnInsufficientFunds() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> service.transfer("Аккаунт 1", "Аккаунт 2", 1000.0));

        assertEquals("Insufficient funds", e.getMessage());
        assertEquals(500.0, from.getBalance(), E);
        assertEquals(100.0, to.getBalance(), E);
        verify(repository, never()).save(from);
        verify(repository, never()).save(to);
        verifyNoInteractions(notifier);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, -5})
    @DisplayName("Перевод некорректной суммы запрещён: ничего не сохраняется и не отправляется")
    void transferFailsOnInvalidAmount(double amount) {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> service.transfer("Аккаунт 1", "Аккаунт 2", amount));

        assertEquals("Сумма должна быть положительной", e.getMessage());
        assertEquals(500.0, from.getBalance(), E);
        verify(repository, never()).save(from);
        verifyNoInteractions(notifier);
    }

    @Test
    @DisplayName("Если счёт-источник не найден, перевод невозможен")
    void transferFailsWhenSourceNotFound() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> service.transfer("Ненайденный аккаунт", "Аккаунт 2", 10.0));

        assertEquals("Аккаунт не найден: Ненайденный аккаунт", e.getMessage());
        assertEquals(100.0, to.getBalance(), E);
        verify(repository, never()).save(to);
        verifyNoInteractions(notifier);
    }

    @Test
    @DisplayName("Если счёт-получатель не найден, деньги с источника не списываются")
    void transferFailsWhenTargetNotFound() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> service.transfer("Аккаунт 1", "Ненайденный аккаунт", 10.0));

        assertEquals("Аккаунт не найден: Ненайденный аккаунт", e.getMessage());
        assertEquals(500.0, from.getBalance(), E);
        verify(repository, never()).save(from);
        verifyNoInteractions(notifier);
    }

    @Test
    @DisplayName("Перевод на тот же счёт запрещён, хранилище даже не вызывается")
    void transferToSameAccountIsRejected() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> service.transfer("Аккаунт 1", "Аккаунт 1", 10.0));

        assertEquals("Нельзя перевести на тот же аккаунт", e.getMessage());
        verifyNoInteractions(repository);
        verifyNoInteractions(notifier);
    }

    @Test
    @DisplayName("Два перевода подряд работают независимо")
    void twoTransfersInARow() {
        service.transfer("Аккаунт 1", "Аккаунт 2", 100.0);
        service.transfer("Аккаунт 1", "Аккаунт 2", 50.0);

        assertEquals(350.0, from.getBalance(), E);
        assertEquals(250.0, to.getBalance(), E);
        verify(repository, times(2)).save(from);
        verify(repository, times(2)).save(to);
    }
}