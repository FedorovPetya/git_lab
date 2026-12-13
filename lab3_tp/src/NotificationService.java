//интерфейс, для отправки текста в каналы
interface Channel {
    void send(String to, String text);
}

class EmailChannel implements Channel {
    @Override
    public void send(String to, String text) {
        System.out.println("Email для: " + to + ", текст: " + text);
    }
}

class SmsChannel implements Channel {
    @Override
    public void send(String to, String text) {
        System.out.println("Sms для: " + to + ", текст: " + text);
    }
}

//Factory Method
public abstract class NotificationService {

    //абстрактный метод, который переопределяют наследники
    protected abstract Channel createChannel();

    public void notifyUser(String user, String text) {
        Channel channel = createChannel();
        channel.send(user, text);
    }
}

class EmailNotificationService extends NotificationService {
    @Override
    protected Channel createChannel() {
        return new EmailChannel();
    }
}

class SmsNotificationService extends NotificationService {
    @Override
    protected Channel createChannel() {
        return new SmsChannel();
    }
}