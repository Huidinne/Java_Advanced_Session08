package Ex_06.factory;

import Ex_06.discount.*;
import Ex_06.payment.*;
import Ex_06.notification.*;

public class MobileAppFactory implements SalesChannelFactory {

    public DiscountStrategy createDiscountStrategy() {
        return new FirstTimeDiscount();
    }

    public PaymentMethod createPaymentMethod() {
        return new MomoPayment();
    }

    public NotificationService createNotificationService() {
        return new PushNotification();
    }
}
