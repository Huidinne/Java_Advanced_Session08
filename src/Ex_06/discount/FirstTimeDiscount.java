package Ex_06.discount;

public class FirstTimeDiscount implements DiscountStrategy {

    public double applyDiscount(double amount) {

        double discount = amount * 0.15;

        System.out.println("Áp dụng giảm giá 15% (lần đầu): " + discount);

        return amount - discount;
    }
}
