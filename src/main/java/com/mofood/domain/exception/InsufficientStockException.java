package com.mofood.domain.exception;

public class InsufficientStockException extends DomainException {
    public InsufficientStockException(String itemId, int requested, int available) {
        super(String.format("Insufficient stock for item [%s]. Requested: %d, Available: %d",
                itemId, requested, available));
    }
}
