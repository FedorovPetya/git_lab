//Building - абстрактный класс для конкретных зданий (Fort, MobileHouse)
public abstract class Building extends GameObject {
    private boolean built;

    protected Building(String name, int x, int y, boolean built) {
        super(name, x, y);
        this.built = built;
    }

    public boolean isBuilt() {
        return built;
    }

    public void finishBuilding() {
        built = true;
    }
}
 