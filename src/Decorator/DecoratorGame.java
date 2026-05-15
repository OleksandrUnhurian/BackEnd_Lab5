package Decorator;

import java.util.function.Function;

public class DecoratorGame {

    public static void main(String[] args) {

        Player warrior = new Player("Knight", 20);

        Function<Player, Player> base = p -> p;

        Function<Player, Player> rageBuff = p -> {
            p.damage += 10;
            return p;
        };

        Function<Player, Player> blessingBuff = p -> {
            p.damage += 5;
            return p;
        };

        Function<Player, Player> poisonDebuff = p -> {
            p.damage -= 3;
            return p;
        };

        Function<Player, Player> fullBuild =
                base
                        .andThen(rageBuff)
                        .andThen(blessingBuff)
                        .andThen(poisonDebuff);

        Player result = fullBuild.apply(warrior);

        System.out.println(result);
    }
}