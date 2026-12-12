//класс крепости использует наследует класс Building и использует интерфейс Attacker
public class Fort extends Building implements Attacker {
    private final int damage;

    public Fort(String name, int x, int y, boolean built) {
        this(name, x, y, built, 25);
    }

    public Fort(String name, int x, int y, boolean built, int damage) {
        super(name, x, y, built);
        this.damage = damage;
    }

    @Override
    public void attack(Unit unit) {
        if (!isBuilt() || !unit.isAlive()) {
            return; //крепость не построена, атаки не будет
        }
        unit.receiveDamage(damage);
    }
}