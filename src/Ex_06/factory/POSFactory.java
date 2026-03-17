package Ex_06.factory;

import Ex_06.discount.*;
import Ex_06.payment.*;
import Ex_06.notification.*;

public class POSFactory implements SalesChannelFactory {

    public DiscountStrategy createDiscountStrategy() {
        return new MemberDiscount();
    }

    public PaymentMethod createPaymentMethod() {
        return new CODPayment();
    }

    public NotificationService createNotificationService() {
        return new PrintReceipt();
    }
}
