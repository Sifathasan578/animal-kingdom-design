package assignment;

public class Crocodile extends Reptile{
    public Crocodile(double weight) {
        super(weight);
    }

    @Override
    public void breathe() {
        System.out.println("Crocodile breathing");
    }

    @Override
    public void buskInSun() {
        System.out.println("Crocodile busking in the sun");
    }

    @Override
    public void walk() {
        System.out.println("Crocodile is walking");
    }

    @Override
    public void swim() {
        System.out.println("Crocodile is swimming");
    }
}
