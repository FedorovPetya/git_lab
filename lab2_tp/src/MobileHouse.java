//класс дома на колесах, использует интерфейс Moveable (может двигаться)
public class MobileHouse extends Building implements Moveable {

    public MobileHouse(String name, int x, int y, boolean built) {
        super(name, x, y, built);
    }

    @Override
    public void moveTo(int x, int y) {
        if (!isBuilt()) {
            System.out.println(getName() + ": недостроенный дом нельзя перемещать");
            return;
        }
        setPosition(x, y);
    }
}
