package Ex_06.factory;

import Ex_06.discount.*;
import Ex_06.payment.*;
import Ex_06.notification.*;

public class WebsiteFactory implements SalesChannelFactory {

    public DiscountStrategy createDiscountStrategy() {
        return new WebsiteDiscount();
    }

    public PaymentMethod createPaymentMethod() {
        return new CreditCardPayment();
    }

    public NotificationService createNotificationService() {
        return new EmailNotification();
    }
}
