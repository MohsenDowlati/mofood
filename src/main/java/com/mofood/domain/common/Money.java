package com.mofood.domain.common;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

public final class Money {
    public static final Currency DEFAULT_CURRENCY=Currency.getInstance("USD");
    public static final Money ZERO = new Money(BigDecimal.ZERO,DEFAULT_CURRENCY);

    private final BigDecimal amount; // I use BigDecimal because of the rounding errors.
    private final Currency currency;

    public Money(BigDecimal amount, Currency currency) {
        Objects.requireNonNull(amount, "amount cannot be null");
        Objects.requireNonNull(currency, "currency cannot be null");
        if (amount.compareTo(BigDecimal.ZERO)<0)
            throw new IllegalArgumentException("amount cannot be negative");

        this.amount = amount.setScale(2, RoundingMode.HALF_EVEN);
        this.currency = currency;
    }

    public static Money of(double amount) {
        return new Money(BigDecimal.valueOf(amount),DEFAULT_CURRENCY);
    }

    public static Money of(BigDecimal amount) {
        return new Money(amount,DEFAULT_CURRENCY);
    }
}