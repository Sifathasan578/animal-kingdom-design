package assignment;

public abstract class Reptile extends Animal implements Walkable, Swimmable {
    public Reptile(double weight) {
        super(weight);
    }

    @Override
    public void breathe() {
        System.out.println("Reptile breathing");
    }

    public abstract void buskInSun();


}
