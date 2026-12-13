void main(String[] args) {
    proxyDemo();
    System.out.println();
    adapterDemo();
    System.out.println();
    bridgeDemo();
}

//Proxy
static void proxyDemo() {
    System.out.println("Proxy - загрузка картинки");
    Image photo = new LazyImage("photo.png");
    System.out.println("Заместитель создан, загрузок файлов: " + HighResImage.loads);

    System.out.println("Первый показ:");
    photo.display();
    System.out.println("Второй показ:");
    photo.display();
    System.out.println("Всего загрузок файла: " + HighResImage.loads);
}

//Adapter
static void adapterDemo() {
    System.out.println("Adapter - оплата через старый банковский API");
    PaymentGateway gateway = new BankAdapter(new OldBankApi(), "11111-111");
    OnlineShop shop = new OnlineShop();

    shop.checkout(gateway, 1500);
    shop.checkout(gateway, 0);      //граничный случай: банк вернёт ошибку
}

//Bridge
static void bridgeDemo() {
    System.out.println("Bridge - пульты и устройства");
    RemoteControl tvRemote = new RemoteControl(new Tv());
    System.out.println(tvRemote.status());
    tvRemote.volumeUp();        // устройство выключено, команда игнорируется
    System.out.println("После volumeUp на выключенном: " + tvRemote.status());
    tvRemote.togglePower();
    tvRemote.volumeUp();
    System.out.println(tvRemote.status());

    AdvancedRemote radioRemote = new AdvancedRemote(new Radio());
    radioRemote.togglePower();
    radioRemote.volumeUp();
    radioRemote.volumeUp();
    System.out.println(radioRemote.status());
    radioRemote.mute();
    System.out.println(radioRemote.status());

    AdvancedRemote tvAdvanced = new AdvancedRemote(new Tv());
    tvAdvanced.togglePower();
    tvAdvanced.mute();
    System.out.println(tvAdvanced.status());
}
