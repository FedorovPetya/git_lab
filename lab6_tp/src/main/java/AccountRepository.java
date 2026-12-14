//Хранилище счетов
public interface AccountRepository {
    BankAccount findByNumber(String accountNumber);
    void save(BankAccount account);
}
