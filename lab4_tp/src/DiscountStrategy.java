//Strategy - способ расчёта скидки в интернет-магазине

public interface DiscountStrategy {
    int apply(int total);
}

//Без скидки
class NoDiscount implements DiscountStrategy {
    @Override
    public int apply(int total) {
        return total;
    }
}

//Скидка в процентах от суммы
class PercentDiscount implements DiscountStrategy {
    private final int percent;

    PercentDiscount(int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Процент должен быть от 0 до 100");
        }
        this.percent = percent;
    }

    @Override
    public int apply(int total) {
        return total - total * percent / 100;
    }
}

//Фиксированная скидка
class FixedDiscount implements DiscountStrategy {
    private final int amount;

    FixedDiscount(int amount) {
        this.amount = amount;
    }

    @Override
    public int apply(int total) {
        return Math.max(0, total - amount);
    }
}