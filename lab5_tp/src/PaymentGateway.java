public interface PaymentGateway {
    boolean pay(int rubles);
}

class OldBankApi {
    String transfer(String account, long kopecks) {
        System.out.println("счёт " + account + ", сумма " + kopecks + " коп.");
        if (kopecks <= 0) {
            return "ERR_AMOUNT";
        }
        return "OK";
    }
}

//Adapter - превращает интерфейс банка в интерфейс магазина.
class BankAdapter implements PaymentGateway {
    private final OldBankApi api;
    private final String account;

    public BankAdapter(OldBankApi api, String account) {
        this.api = api;
        this.account = account;
    }

    @Override
    public boolean pay(int rubles) {
        String code = api.transfer(account, rubles * 100L);
        return "OK".equals(code);
    }
}
class OnlineShop {
    void checkout(PaymentGateway gateway, int amount) {
        if (gateway.pay(amount)) {
            System.out.println("Заказ на " + amount + " руб. оплачен");
        } else {
            System.out.println("Оплата на " + amount + " руб. не прошла");
        }
    }
}