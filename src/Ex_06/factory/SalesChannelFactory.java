package Ex_06.factory;

import Ex_06.discount.*;
import Ex_06.payment.*;
import Ex_06.notification.*;

public interface SalesChannelFactory {

    DiscountStrategy createDiscountStrategy();

    PaymentMethod createPaymentMethod();

    NotificationService createNotificationService();

}
