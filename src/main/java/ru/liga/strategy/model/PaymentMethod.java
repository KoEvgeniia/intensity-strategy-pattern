package ru.liga.strategy.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum PaymentMethod {

    CASH("наличными"),
    CASHLESS("безнал"),
    CARD("картой");

    private final String description;
}