package ru.liga.strategy.factory;

import ru.liga.strategy.model.PaymentMethod;
import ru.liga.strategy.service.CardPaymentService;
import ru.liga.strategy.service.CashPaymentService;
import ru.liga.strategy.service.CashlessPaymentService;
import ru.liga.strategy.service.PaymentService;

public class PaymentFactory {
    public PaymentService createPaymentService(PaymentMethod paymentMethod) {
        return switch (paymentMethod) {
            case CASH -> new CashPaymentService();
            case CASHLESS -> new CashlessPaymentService();
            case CARD -> new CardPaymentService();
        };
    }
}
