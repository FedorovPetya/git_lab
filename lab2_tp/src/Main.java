public class Main {
    static void main(String[] args) {
        Archer archer = new Archer("Allied archer", 0, 0);
        Archer enemy = new Archer("Enemy archer", 3, 4);
        Fort fort = new Fort("Fort", 5, 5, true);
        MobileHouse house = new MobileHouse("Mobile House", 1, 1, false);

        System.out.println(archer);
        System.out.println(fort);
        System.out.println(house);
        System.out.println();

        archer.attack(enemy);
        System.out.println("HP врага после лучника: " + enemy.getHp());

        fort.attack(enemy);
        System.out.println("HP врага после крепости: " + enemy.getHp());

        fort.attack(enemy);
        fort.attack(enemy);
        System.out.println("HP врага: " + enemy.getHp() + ", жив: " + enemy.isAlive());
        System.out.println();

        house.moveTo(10, 10);
        house.finishBuilding();
        house.moveTo(10, 10);
        System.out.println(house);

        archer.moveTo(2, 2);
        System.out.println(archer);
    }
}

interface Attacker {
    void attack(Unit unit);
}

interface Moveable {
    void moveTo(int x, int y);
}
