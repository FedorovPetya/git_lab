import java.util.ArrayList;
import java.util.List;

//Контекст стратегии -  корзина покупок.
public class ShoppingCart {
    private final List<Integer> prices = new ArrayList<>();
    private DiscountStrategy strategy;

    public ShoppingCart(DiscountStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(DiscountStrategy strategy) {
        this.strategy = strategy;
    }

    public void addItem(int price) {
        prices.add(price);
    }

    public int subtotal() {
        int sum = 0;
        for (int price : prices) {
            sum += price;
        }
        return sum;
    }

    public int total() {
        return strategy.apply(subtotal());
    }
}