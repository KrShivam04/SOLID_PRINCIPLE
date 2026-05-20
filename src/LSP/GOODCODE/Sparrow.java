package LSP.GOODCODE;

public class Sparrow implements EatingBird, FlyingBird {
    @Override
    public void eat() {
        System.out.println("Sparrow eats grains.");
    }

    @Override
    public void fly() {
        System.out.println("Sparrow flys.");
    }
}
