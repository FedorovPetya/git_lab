//абстрактный класс Unit, наследник главного класса gameObject
public abstract class Unit extends GameObject {
    private int hp;

    protected Unit(String name, int x, int y, int hp) {
        super(name, x, y);
        this.hp = hp;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public float getHp() {
        return hp;
    }

    public void receiveDamage(int damage) {
        if (damage <= 0 || !isAlive()) { //урон не может быть меньше 0
            return;                      //также урон не может быть получен если юнит уже мертв
        }
        hp = Math.max(0, hp - damage);
    }
}