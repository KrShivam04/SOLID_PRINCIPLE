package ISP.BADCODE;

interface Worker {

    void work();

    void eat();

    void sleep();
}

class HumanWorker implements Worker {

    @Override
    public void work() {
        System.out.println("Human is working");
    }

    @Override
    public void eat() {
        System.out.println("Human is eating");
    }

    @Override
    public void sleep() {
        System.out.println("Human is sleeping");
    }
}

class RobotWorker implements Worker {

    @Override
    public void work() {
        System.out.println("Robot is working");
    }

    @Override
    public void eat() {

        // Robot does not eat
        throw new UnsupportedOperationException("Robot doesn't eat");
    }

    @Override
    public void sleep() {

        // Robot does not sleep
        throw new UnsupportedOperationException("Robot doesn't sleep");
    }
}

public class Main {

    public static void main(String[] args) {

        Worker human = new HumanWorker();

        Worker robot = new RobotWorker();

        human.work();
        human.eat();
        human.sleep();

        robot.work();

        // Problematic methods
        robot.eat();
        robot.sleep();
    }
}