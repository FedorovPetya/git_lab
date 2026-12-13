//Общий интерфейс для картинки и прокси
public interface Image {
    void display();
}

//реальный объект
class HighResImage implements Image {
    static int loads = 0;       // сколько раз реально загружали файлы

    private final String fileName;

    HighResImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }

    private void loadFromDisk() {
        loads++;
        System.out.println("загружается тяжёлый файл " + fileName);
    }

    @Override
    public void display() {
        System.out.println("Показываем " + fileName);
    }
}

//Proxy
class LazyImage implements Image {
    private final String fileName;
    private HighResImage real;      // пока null: настоящая картинка не загружена

    LazyImage(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void display() {
        if (real == null) {
            real = new HighResImage(fileName);   // создаём реальный объект при первой необходимости
        }
        real.display();                          // дальше просто делегируем ему вызов
    }
}