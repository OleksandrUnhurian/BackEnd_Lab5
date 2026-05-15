package Factory;

public class Hero {

    private String type;

    public Hero(String type) {
        this.type = type;
    }

    public void info() {
        System.out.println("Створено героя: " + type);
    }
}