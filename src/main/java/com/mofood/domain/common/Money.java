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

    public Money add(Money money) {
        checkSameCurrency(money);
        return new Money(this.amount.add(money.amount),this.currency);
    }

    public Money multiply(int factor) {
        if (factor < 0)
            throw new IllegalArgumentException("factor cannot be negative");
        return new Money(this.amount.multiply(BigDecimal.valueOf(factor)),this.currency);
    }

    public boolean isGreaterThan(Money money) {
        checkSameCurrency(money);
        return this.amount.compareTo(money.amount) > 0;
    }

    private void checkSameCurrency(Money money) {
        Objects.requireNonNull(money, "money operand cannot be null");
        if (!this.currency.equals(money.currency))
            throw new IllegalArgumentException("Currency mismatch: " + this.currency + " vs " + money.currency);
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Currency getCurrency() {
        return currency;
    }

    @Override
    public boolean equals(Object o) {
        if (this==o) return true;
        if (!(o instanceof Money)) return false;
        Money money = (Money) o;
        return amount.compareTo(money.amount) == 0 && Objects.equals(currency,money.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), currency);
    }

    @Override
    public String toString() {
        return currency.getSymbol()+" "+amount.toPlainString();
    }
}