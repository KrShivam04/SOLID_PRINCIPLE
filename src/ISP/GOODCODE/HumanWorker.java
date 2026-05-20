package ISP.GOODCODE;

public class HumanWorker implements WorkInterface, EatInterface, SleepInterface {

    @Override
    public void eat() {
        System.out.println("HumanWorker eats to work.");
    }

    @Override
    public void sleep() {
        System.out.println("HumanWorker sleeps to work.");
    }

    @Override
    public void work() {
        System.out.println("HumanWorker works after eat and sleeps.");
    }

}
