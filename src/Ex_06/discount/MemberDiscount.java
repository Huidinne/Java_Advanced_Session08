package Ex_06.discount;

public class MemberDiscount implements DiscountStrategy {

    public double applyDiscount(double amount) {

        double discount = amount * 0.05;

        System.out.println("Áp dụng giảm giá 5% thành viên: " + discount);

        return amount - discount;
    }
}
