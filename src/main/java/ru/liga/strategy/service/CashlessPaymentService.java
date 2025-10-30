package ru.liga.strategy.service;

public class CashlessPaymentService extends PaymentService {

    @Override
    public void receiveMoney() {
        System.out.println("Курьер проверяет безналичную оплату у клиента");
    }
    @Override
    public void backToStore() {
        System.out.println("Курьер возвращается в магазин");
    }
}
