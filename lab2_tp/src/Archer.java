// Лучник - наследник класса юнит. Может атаковать и перемещаться.
public class Archer extends Unit implements Attacker, Moveable {
    private final int damage;

    public Archer(String name, int x, int y) {
        this(name, x, y, 50, 10);
    }

    public Archer(String name, int x, int y, int hp, int damage) {
        super(name, x, y, hp);
        this.damage = damage;
    }

    @Override
    public void attack(Unit unit) {
        if (!isAlive() || !unit.isAlive()) {
            return;
        }
        unit.receiveDamage(damage);
    }

    @Override
    public void moveTo(int x, int y) {
        if (isAlive()) {
            setPosition(x, y);
        }
    }
}