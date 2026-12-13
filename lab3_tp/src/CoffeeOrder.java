import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class CoffeeOrder {

    private final String drink;
    private final String size;
    private final boolean withMilk;
    private final List<String> syrups;
    private final boolean takeAway;

    // конструктор приватный: объект можно получить только через Builder
    private CoffeeOrder(Builder b) {
        this.drink = b.drink;
        this.size = b.size;
        this.withMilk = b.withMilk;
        this.syrups = Collections.unmodifiableList(new ArrayList<>(b.syrups));
        this.takeAway = b.takeAway;
    }

    @Override
    public String toString() {
        return drink + " (" + size + ")"
                + (withMilk ? ", с молоком" : "")
                + (syrups.isEmpty() ? "" : ", сиропы: " + syrups)
                + (takeAway ? ", с собой" : ", в зале");
    }

    //Строитель - хранит настройки, пока постепенно добавляются части
    public static class Builder {
        private final String drink;
        private String size = "M";
        private boolean withMilk;
        private final List<String> syrups = new ArrayList<>();
        private boolean takeAway;

        public Builder(String drink) {
            this.drink = drink;
        }

        public Builder size(String size) {
            this.size = size;
            return this;           // возвращаем себя, чтобы можно было писать цепочкой
        }

        public Builder withMilk() {
            this.withMilk = true;
            return this;
        }

        public Builder addSyrup(String syrup) {
            this.syrups.add(syrup);
            return this;
        }

        public Builder takeAway() {
            this.takeAway = true;
            return this;
        }

        public CoffeeOrder build() {
            // проверки на корректность заказа
            if (drink == null || drink.isBlank()) {
                throw new IllegalStateException("Не указан напиток");
            }
            if (!size.equals("S") && !size.equals("M") && !size.equals("L")) {
                throw new IllegalStateException("Размер должен быть S, M или L");
            }
            if (syrups.size() > 3) {
                throw new IllegalStateException("Не больше трёх сиропов");
            }
            return new CoffeeOrder(this);
        }
    }
}
