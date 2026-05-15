package Decorator;

public class Player {

    String name;
    int damage;

    public Player(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    @Override
    public String toString() {
        return name + " damage = " + damage;
    }
}