package ru.liga.strategy.service;

public class CardPaymentService extends PaymentService {

    @Override
    public void receiveMoney() {
        System.out.println("Курьер производит оплату по карте у клиента");
    }
    @Override
    public void backToStore() {
        System.out.println("Курьер возвращается в магазин с оплатой");
    }
}
