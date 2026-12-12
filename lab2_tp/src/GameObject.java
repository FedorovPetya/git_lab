public abstract class GameObject {
    private static int nextId = 1;
    private final int id;
    private final String name;
    private int x;
    private int y;

    protected GameObject(String name, int x, int y) {
        this.id = nextId++;
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    protected void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " №" + id + " '" + name + "' (" + x + ", " + y + ")";
    }
}