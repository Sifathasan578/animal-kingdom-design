package assignment;

public class Camel extends Mammal{
    public Camel(double weight) {
        super(weight);
    }

    @Override
    public void breathe() {
        System.out.println("Camel breathing");
    }

    @Override
    public void growHair() {
        System.out.println("Camel growing hair");
    }

    @Override
    public void walk() {
        System.out.println("Camel is walking");
    }
}
