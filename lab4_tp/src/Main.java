import java.util.Iterator;
import java.util.NoSuchElementException;

void main(String[] args) {
    strategyDemo();
    System.out.println();
    chainDemo();
    System.out.println();
    iteratorDemo();
}

//Strategy
static void strategyDemo() {
    System.out.println("Strategy - скидки в корзине");
    ShoppingCart cart = new ShoppingCart(new NoDiscount());
    cart.addItem(3000);
    cart.addItem(1500);
    cart.addItem(2500);
    System.out.println("Сумма без скидки: " + cart.subtotal());

    System.out.println("Без скидки: " + cart.total());

    cart.setStrategy(new PercentDiscount(10));     // меняем стратегию, вызов total() тот же
    System.out.println("Скидка 10%: " + cart.total());

    cart.setStrategy(new FixedDiscount(1000));
    System.out.println("Промокод -1000: " + cart.total());

    cart.setStrategy(new FixedDiscount(10_000));   // граничный случай: скидка больше суммы
    System.out.println("Промокод -10000: " + cart.total());
    try {
        new PercentDiscount(150);
    } catch (IllegalArgumentException e) {
        System.out.println("Ошибка: " + e.getMessage());
    }
}

//Chain of Responsibility
static void chainDemo() {
    System.out.println("Chain of Responsibility - согласование расходов");
    Approver teamLead = new TeamLead();
    teamLead.setNext(new Manager()).setNext(new Director());

    System.out.println(teamLead.handle(new ExpenseRequest("Клавиатура", 3_000)));
    System.out.println(teamLead.handle(new ExpenseRequest("Ноутбук", 45_000)));
    System.out.println(teamLead.handle(new ExpenseRequest("Телевизор", 400_000)));
    System.out.println(teamLead.handle(new ExpenseRequest("Новый офис", 5_000_000)));

    Approver manager = new Manager();
    manager.setNext(new TeamLead());
    System.out.println(manager.handle(new ExpenseRequest("Клавиатура", 3_000)));
}

//Iterator
static void iteratorDemo() {
    System.out.println("Iterator - книжная полка");
    Bookshelf shelf = new Bookshelf();
    shelf.add(new Book("Война и мир", "Л. Толстой"));
    shelf.add(new Book("Мастер и Маргарита", "М. Булгаков"));
    shelf.add(new Book("Преступление и наказание", "Ф. Достоевский"));

    System.out.println("Цикл for-each:");
    for (Book book : shelf) {
        System.out.println("  " + book.title() + " - " + book.author());
    }

    System.out.println("Два независимых итератора:");
    Iterator<Book> first = shelf.iterator();
    Iterator<Book> second = shelf.iterator();
    System.out.println(" first: " + first.next().title());
    System.out.println(" first: " + first.next().title());
    System.out.println(" second: " + second.next().title());

    System.out.println("Обратный обход:");
    Iterator<Book> back = shelf.reverseIterator();
    while (back.hasNext()) {
        System.out.println("  " + back.next().title());
    }

    try {
        back.next();                                                
    } catch (NoSuchElementException e) {
        System.out.println("Ошибка: " + e.getMessage());
    }

    Bookshelf empty = new Bookshelf();
    int count = 0;
    for (Book ignored : empty) {
        count++;
    }
    System.out.println("Книг в пустой полке: " + count);
}
