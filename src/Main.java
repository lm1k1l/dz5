public class Main {
    public static void main(String[] args) {
        Boss boss = new Boss();
        boss.setHealth(1000);
        boss.setDamage(80);
        boss.setDefenseType("Магическая броня");

        System.out.println("Информация о боссе:");
        System.out.println("Здоровье: " + boss.getHealth());
        System.out.println("Урон: " + boss.getDamage());
        System.out.println("Тип защиты: " + boss.getDefenseType());

        Hero[] heroes = createHeroes();

        System.out.println("\n\nИнформация о героях:");
        for (Hero hero : heroes) {
            System.out.println("Здоровье: " + hero.getHealth() +
                    ", Урон: " + hero.getDamage() +
                    ", Суперсила: " + hero.getSuperPower());
        }
    }

    public static Hero[] createHeroes() {
        Hero hero1 = new Hero(300, 40, "Огненный шар");
        Hero hero2 = new Hero(250, 50);
        Hero hero3 = new Hero(400, 35, "Ледяной щит");

        Hero[] heroes = { hero1, hero2, hero3 };
        return heroes;
    }
}