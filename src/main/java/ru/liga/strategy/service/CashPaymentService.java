package ru.liga.strategy.service;

public class CashPaymentService extends PaymentService {

    @Override
    public void receiveMoney() {
        System.out.println("Курьер получает деньги у клиента");
    }
    @Override
    public void backToStore() {
        System.out.println("Курьер возвращается в магазин с деньгами");
    }
}
