package ExecuteAround;

public class ExecuteAroundGame {

    public static void main(String[] args) {

        executeQuest(() -> {

            System.out.println("Герой входить у печеру...");
            System.out.println("Битва з драконом...");
            System.out.println("Дракон переможений!");

        });
    }

    static void executeQuest(Runnable action) {

        System.out.println("=== ПОЧАТОК КВЕСТУ ===");
        System.out.println("Завантаження карти...");
        System.out.println("Підготовка ресурсів...");

        try {

            action.run();

        } finally {

            System.out.println("Збереження прогресу...");
            System.out.println("Очищення ресурсів...");
            System.out.println("=== КІНЕЦЬ КВЕСТУ ===");
        }
    }
}