package assignment;

public class Tuna extends Fish{
    public Tuna(double weight) {
        super(weight);
    }

    @Override
    public void breathe() {
        System.out.println("Tuna breathing");
    }

    @Override
    public void layEggs() {
        System.out.println("Tuna laying eggs");
    }

    @Override
    public void swim() {
        System.out.println("Tuna is swimming");
    }
}
