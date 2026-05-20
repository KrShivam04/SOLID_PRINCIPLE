package OCP.GOODCODE;

public class Main {
    public static void main(String[] args) {
        DiscountCalculator discountCalculator = new DiscountCalculator();

        RegularCustomer regularCustomer = new RegularCustomer();

        double calculatedDiscount = discountCalculator.discountCalculator(regularCustomer, 5000);
        System.out.println(calculatedDiscount);

        PremiumCustomer premiumCustomer = new PremiumCustomer();
        double premiumCalculatedDiscount = discountCalculator.discountCalculator(premiumCustomer, 5000);
        System.out.println(premiumCalculatedDiscount);

        VIPCustomer  vipCustomer = new VIPCustomer();
        double vipCalculatedDiscount = discountCalculator.discountCalculator(vipCustomer, 5000);
        System.out.println(vipCalculatedDiscount);

    }
}
