//Singleton
public class ConnectionManager {

    // volatile нужен, чтобы другие потоки сразу видели изменения переменной
    private static volatile ConnectionManager instance;

    private final String url;
    private int openedConnections;

    // приватный конструктор: снаружи создать объект через new нельзя
    private ConnectionManager() {
        this.url = "url.ru";
    }

    public static ConnectionManager getInstance() {
        if (instance == null) {
            synchronized (ConnectionManager.class) { //syncronized нужен чтобы только один поток одновременно выполнял метод
                if (instance == null) {
                    instance = new ConnectionManager();
                }
            }
        }
        return instance;
    }

    public synchronized String openConnection() {
        openedConnections++;
        return "Подключение №" + openedConnections + " к " + url;
    }

    public synchronized int getOpenedConnections() {
        return openedConnections;
    }
}