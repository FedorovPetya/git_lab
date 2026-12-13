// выбрасывает ошибку если поток прерывается другим потоком
void main(String[] args) throws InterruptedException {
    //Singleton
    System.out.println("Singleton");
    System.out.println();
    ConnectionManager a = ConnectionManager.getInstance();
    ConnectionManager b = ConnectionManager.getInstance();
    System.out.println("Один и тот же объект: " + (a == b));
    System.out.println(a.openConnection());
    System.out.println(b.openConnection());
    System.out.println("Всего подключений: " + a.getOpenedConnections());

    // проверка из нескольких потоков: экземпляр должен быть один
    ConnectionManager[] fromThreads = new ConnectionManager[4];
    Thread[] threads = new Thread[4];
    for (int i = 0; i < threads.length; i++) {
        final int index = i;
        threads[i] = new Thread(() -> fromThreads[index] = ConnectionManager.getInstance());
        threads[i].start();
    }
    for (Thread t : threads) {
        t.join();
    }
    boolean same = true;
    for (ConnectionManager m : fromThreads) {
        same = (m == a);
    }
    System.out.println("Во всех потоках один экземпляр: " + same);

    //Factory Method
    System.out.println();
    System.out.println("Factory Method");
    System.out.println();
    NotificationService email = new EmailNotificationService();
    NotificationService sms = new SmsNotificationService();
    email.notifyUser("example@gmail.com", "Заказ готов");
    sms.notifyUser("+7 999-999-99-99", "Заказ готов");

    //Abstract Factory
    System.out.println();
    System.out.println("Abstract Factory");
    System.out.println();
    System.out.println(new Booking(new EconomyHotelFactory()).summary());
    System.out.println(new Booking(new LuxuryHotelFactory()).summary());

    //Builder
    System.out.println();
    System.out.println("Builder");
    System.out.println();
    CoffeeOrder order = new CoffeeOrder.Builder("Капучино")
            .size("L")
            .withMilk()
            .addSyrup("карамель")
            .takeAway()
            .build();
    System.out.println(order);

    try {
        new CoffeeOrder.Builder("Эспрессо").size("XXL").build();
    } catch (IllegalStateException e) {
        System.out.println("Ошибка сборки: " + e.getMessage());
    }
}
