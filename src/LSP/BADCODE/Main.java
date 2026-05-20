package LSP.BADCODE;

class Bird {

    public void fly() {
        System.out.println("Bird is flying");
    }
}

class Sparrow extends Bird {

    @Override
    public void fly() {
        System.out.println("Sparrow is flying");
    }
}

class Ostrich extends Bird {

    @Override
    public void fly() {

        // Ostrich cannot fly
        throw new UnsupportedOperationException("Ostrich can't fly");
    }
}

public class Main {

    public static void makeBirdFly(Bird bird) {
        bird.fly();
    }

    public static void main(String[] args) {

        Bird sparrow = new Sparrow();

        Bird ostrich = new Ostrich();

        makeBirdFly(sparrow);

        // Problem occurs here
        makeBirdFly(ostrich);
    }
}