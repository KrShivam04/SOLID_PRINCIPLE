package OCP.BADCODE;

public class DiscountCalculator {

    public double calculateDiscount(String customerType, double amount) {

        if (customerType.equalsIgnoreCase("REGULAR")) {
            return amount * 0.05;
        }

        else if (customerType.equalsIgnoreCase("PREMIUM")) {
            return amount * 0.10;
        }

        else if (customerType.equalsIgnoreCase("VIP")) {
            return amount * 0.20;
        }

        return 0;
    }

    public static void main(String[] args) {

        DiscountCalculator calculator = new DiscountCalculator();

        double regularDiscount =
                calculator.calculateDiscount("REGULAR", 5000);

        double premiumDiscount =
                calculator.calculateDiscount("PREMIUM", 5000);

        double vipDiscount =
                calculator.calculateDiscount("VIP", 5000);

        System.out.println("Regular Discount: " + regularDiscount);

        System.out.println("Premium Discount: " + premiumDiscount);

        System.out.println("VIP Discount: " + vipDiscount);
    }
}