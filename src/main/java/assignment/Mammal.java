package assignment;

public abstract class Mammal extends Animal implements Walkable {
    public Mammal(double weight) {
        super(weight);
    }

    @Override
    public void breathe() {
        System.out.println("Mammal breathing");
    }

    public abstract void growHair();

    @Override
    public void walk() {
        System.out.println("Reptile is walking");
    }
}