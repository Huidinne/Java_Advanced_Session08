package Ex_06.service;

import Ex_06.discount.*;
import Ex_06.payment.*;
import Ex_06.notification.*;
import Ex_06.factory.*;

public class OrderService {

    private DiscountStrategy discount;
    private PaymentMethod payment;
    private NotificationService notification;

    public OrderService(SalesChannelFactory factory) {

        discount = factory.createDiscountStrategy();
        payment = factory.createPaymentMethod();
        notification = factory.createNotificationService();
    }

    public void processOrder(double price, int quantity) {

        double total = price * quantity;

        double finalAmount = discount.applyDiscount(total);

        payment.pay(finalAmount);

        notification.send("Đơn hàng thành công");
    }
}
