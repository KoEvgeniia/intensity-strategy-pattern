package ru.liga.strategy.service;

public abstract class PaymentService {
    abstract protected void receiveMoney();
    abstract protected void backToStore();

    public final void receivePayment() {
        sendCourier();
        receiveMoney();
        backToStore();
        System.out.println("Заказ доставлен, деньги в магазине, profit!");
    }

    private void sendCourier() {
        System.out.println("Отправляем курьера");
    }
}