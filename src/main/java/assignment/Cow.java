package assignment;

public class Cow extends Mammal{
    public Cow(double weight) {
        super(weight);
    }

    @Override
    public void breathe() {
        System.out.println("Cow breathing");
    }

    @Override
    public void growHair() {
        System.out.println("Cow growing hair");
    }

    @Override
    public void walk() {
        System.out.println("Cow is walking");
    }
}
