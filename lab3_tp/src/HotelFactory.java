// два интерфейса, для реализации продуктов, связанных между собой
interface Room {
    String describe();
}

interface Breakfast {
    String describe();
}

// главный интерфейс Abstract Factory -фабрика, которая создаёт семейство связанных продуктов
public interface HotelFactory {
    Room createRoom();
    Breakfast createBreakfast();
}

class EconomyRoom implements Room {
    @Override
    public String describe() {
        return "Эконом-номер: 1 кровать, 10 кв. м";
    }
}

class EconomyBreakfast implements Breakfast {
    @Override
    public String describe() {
        return "Завтрак: каша и чай";
    }
}

class EconomyHotelFactory implements HotelFactory {
    @Override
    public Room createRoom() {
        return new EconomyRoom();
    }

    @Override
    public Breakfast createBreakfast() {
        return new EconomyBreakfast();
    }
}

class LuxuryRoom implements Room {
    @Override
    public String describe() {
        return "Люкс: 2 комнаты, 45 кв. м";
    }
}

class LuxuryBreakfast implements Breakfast {
    @Override
    public String describe() {
        return "Завтрак: шведский стол";
    }
}

class LuxuryHotelFactory implements HotelFactory {
    @Override
    public Room createRoom() {
        return new LuxuryRoom();
    }

    @Override
    public Breakfast createBreakfast() {
        return new LuxuryBreakfast();
    }
}

//Клиент - работает только с интерфейсом фабрики
class Booking {
    private final Room room;
    private final Breakfast breakfast;

    Booking(HotelFactory factory) {
        this.room = factory.createRoom();
        this.breakfast = factory.createBreakfast();
    }

    String summary() {
        return room.describe() + "; " + breakfast.describe();
    }
}