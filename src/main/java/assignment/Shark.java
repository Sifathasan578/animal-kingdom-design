package assignment;

public class Shark extends Fish{
    public Shark(double weight) {
        super(weight);
    }

    @Override
    public void breathe() {
        System.out.println("Shark breathing");
    }

    @Override
    public void layEggs() {
        System.out.println("Shark laying eggs");
    }

    @Override
    public void swim() {
        System.out.println("Shark is swimming");
    }
}
