package Strategy;

import java.util.function.BiFunction;

public class StrategyGame {

    public static void main(String[] args) {

        Character hero = new Character("Knight", 100);
        Character enemy = new Character("Orc", 80);

        BiFunction<Character, Character, Integer> swordAttack =
                (attacker, target) -> 15;

        BiFunction<Character, Character, Integer> fireballAttack =
                (attacker, target) -> 30;

        BiFunction<Character, Character, Integer> criticalAttack =
                (attacker, target) -> 50;

        executeAttack(hero, enemy, swordAttack);
        executeAttack(hero, enemy, fireballAttack);
        executeAttack(hero, enemy, criticalAttack);
    }

    static void executeAttack(
            Character attacker,
            Character target,
            BiFunction<Character, Character, Integer> strategy
    ) {

        int damage = strategy.apply(attacker, target);

        System.out.println(attacker.getName() + " атакує!");

        target.takeDamage(damage);

        System.out.println();
    }
}