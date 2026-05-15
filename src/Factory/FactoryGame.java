package Factory;

import java.util.Map;
import java.util.function.Supplier;

public class FactoryGame {

    public static void main(String[] args) {

        Map<String, Supplier<Hero>> heroFactory = Map.of(
                "warrior", () -> new Hero("Warrior"),
                "mage", () -> new Hero("Mage"),
                "archer", () -> new Hero("Archer")
        );

        Hero hero1 = heroFactory.get("warrior").get();
        Hero hero2 = heroFactory.get("mage").get();
        Hero hero3 = heroFactory.get("archer").get();

        hero1.info();
        hero2.info();
        hero3.info();
    }
}