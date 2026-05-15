import Strategy.StrategyGame;
import Factory.FactoryGame;
import Decorator.DecoratorGame;
import ExecuteAround.ExecuteAroundGame;

public class Main {

    public static void main(String[] args) {

        System.out.println("========== STRATEGY ==========");
        StrategyGame.main(args);

        System.out.println("========== FACTORY METHOD ==========");
        FactoryGame.main(args);

        System.out.println("========== DECORATOR ==========");
        DecoratorGame.main(args);

        System.out.println("========== EXECUTE AROUND ==========");
        ExecuteAroundGame.main(args);

        System.out.println("========== END ==========");
    }
}