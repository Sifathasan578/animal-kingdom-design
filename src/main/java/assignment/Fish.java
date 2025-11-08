package assignment;

public abstract class Fish extends Animal implements Swimmable {
    public Fish(double weight) {
        super(weight);
    }

    @Override
    public void breathe() {
        System.out.println("Fish breathing");
    }

    public abstract void layEggs();
}
