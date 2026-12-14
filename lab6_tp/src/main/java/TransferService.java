//Перевод денег между счетами
public class TransferService {
    private final AccountRepository repository;
    private final NotificationService notifier;

    public TransferService(AccountRepository repository, NotificationService notifier) {
        this.repository = repository;
        this.notifier = notifier;
    }

    public void transfer(String fromNumber, String toNumber, double amount) {
        if (fromNumber.equals(toNumber)) {
            throw new IllegalArgumentException("Нельзя перевести на тот же аккаунт");
        }

        BankAccount from = repository.findByNumber(fromNumber);
        BankAccount to = repository.findByNumber(toNumber);
        if (from == null) {
            throw new IllegalArgumentException("Аккаунт не найден: " + fromNumber);
        }
        if (to == null) {
            throw new IllegalArgumentException("Аккаунт не найден: " + toNumber);
        }
        from.withdraw(amount);
        to.deposit(amount);

        repository.save(from);
        repository.save(to);

        notifier.send(fromNumber, "Списано: " + amount);
        notifier.send(toNumber, "Получено: " + amount);
    }
}
