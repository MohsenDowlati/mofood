package com.mofood.domain.model.restaurant;

import com.mofood.domain.exception.InsufficientStockException;

import java.util.concurrent.atomic.AtomicInteger;

public class InventoryItem {
    private final String itemId;
    private final String name;
    private final AtomicInteger availableStock;

    public InventoryItem(String itemId, String name, int initStock) {
        if (initStock < 0)
            throw new IllegalArgumentException("Initial Stock cannot be negative.");
        this.itemId = itemId;
        this.name = name;
        this.availableStock = new AtomicInteger(initStock);
    }

    // compare and swap loop
    public void atomicReverse(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("quantity cannot be positive.");

        while (true) {
            int current = availableStock.get();
            if (current < quantity) throw new InsufficientStockException(itemId, quantity, current);
            if (availableStock.compareAndSet(current, current - quantity)) return;
        }
    }

    public void atomicRelease(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("quantity cannot be positive.");

        availableStock.addAndGet(quantity);
    }

    public String getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public int getAvailableStock() {
        return availableStock.get();
    }
}