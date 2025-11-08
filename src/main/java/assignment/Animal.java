package assignment;

public abstract class Animal {
    private final double weight;

    public Animal(double weight) {
        this.weight = weight;
    }

    public abstract void breathe(); // abstract method, will be implemented in child classes

    public double getWeight() {
        return weight;
    }
}