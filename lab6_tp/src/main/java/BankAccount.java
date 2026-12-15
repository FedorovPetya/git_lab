//Банковский счёт
public class BankAccount {
    private final String accountNumber;
    private double balance;
    public BankAccount(String accountNumber) {
        this(accountNumber, 0.0);
    }

    public BankAccount(String accountNumber, double balance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Номер аккаунта не может быть пустым");
        }
        if (Double.isNaN(balance) || Double.isInfinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Баланс не может быть отрицательным числом");
        }
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        checkAmount(amount);
        balance += amount;
    }

    public void withdraw(double amount) {
        checkAmount(amount);
        if (amount > balance) {
            throw new IllegalArgumentException("Недтстаточно средств");
        }
        balance -= amount;
    }
    private static void checkAmount(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
    }
}