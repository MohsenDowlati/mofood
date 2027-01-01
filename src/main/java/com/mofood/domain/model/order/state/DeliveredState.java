package com.mofood.domain.model.order.state;

public class DeliveredState implements OrderState {
    @Override
    public String getName() {
        return "DELIVERED";
    }
}
