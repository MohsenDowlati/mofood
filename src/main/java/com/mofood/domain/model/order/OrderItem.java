package com.mofood.domain.model.order;

import com.mofood.domain.common.Money;

import java.util.Objects;

public final class OrderItem {
    private final String menuItemId;
    private final String name;
    private final Money unitPrice;
    private final int quantity;

    public OrderItem(String menuItemId, String name, Money unitPrice, int quantity) {
        this.menuItemId = Objects.requireNonNull(menuItemId, "menuItemId cannot be null");
        this.name = Objects.requireNonNull(name, "name cannot be null");
        this.unitPrice = Objects.requireNonNull(unitPrice, "unitPrice cannot be null");
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        this.quantity = quantity;
    }

    public Money subtotal() {
        return unitPrice.multiply(quantity);
    }

    public String getMenuItemId() { return menuItemId; }
    public String getName() { return name; }
    public Money getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
}