package assignment;

public class Turtle extends Reptile{
    public Turtle(double weight) {
        super(weight);
    }

    @Override
    public void breathe() {
        System.out.println("Turtle breathing");
    }

    @Override
    public void buskInSun() {
        System.out.println("Turtle busking in the sun");
    }

    @Override
    public void walk() {
        System.out.println("Turtle is walking");
    }

    @Override
    public void swim() {
        System.out.println("Turtle is swimming");
    }
}
