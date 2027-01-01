package com.mofood.domain.model.restaurant;

import com.mofood.domain.model.order.OrderItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentInventoryManager {
    private final Map<String, InventoryItem> stockRegistry = new ConcurrentHashMap<>();

    public void registerItem(String itemId, String name, int stock) {
        stockRegistry.put(itemId, new InventoryItem(itemId, name, stock));
    }

    public int getStock(String itemId) {
        InventoryItem item = stockRegistry.get(itemId);
        return (item != null) ? item.getAvailableStock() : 0;
    }

    public synchronized void reserveAllOrNone(List<OrderItem> items) {
        List<OrderItem> successfullyReserved = new ArrayList<>();

        try {
            for (OrderItem item : items) {
                InventoryItem stockItem = stockRegistry.get(item.getMenuItemId());
                if (stockItem == null) {
                    throw new IllegalArgumentException("Unknown inventory item: " + item.getMenuItemId());
                }
                stockItem.atomicReverse(item.getQuantity());
                successfullyReserved.add(item);
            }
        } catch (Exception ex) {
            for (OrderItem rollbackItem : successfullyReserved) {
                stockRegistry.get(rollbackItem.getMenuItemId()).atomicRelease(rollbackItem.getQuantity());
            }
            throw ex;
        }
    }

    public void releaseBatch(List<OrderItem> items) {
        for (OrderItem item : items) {
            InventoryItem stockItem = stockRegistry.get(item.getMenuItemId());
            if (stockItem != null) {
                stockItem.atomicRelease(item.getQuantity());
            }
        }
    }
}
