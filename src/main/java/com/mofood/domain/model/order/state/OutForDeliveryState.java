package com.mofood.domain.model.order.state;

import com.mofood.domain.model.order.Order;

public class OutForDeliveryState implements OrderState {
    @Override
    public String getName() {
        return "OUT_FOR_DELIVERY";
    }

    @Override
    public void completeDelivery(Order order) {
        order.transitionTo(new DeliveredState());
    }
    // Cannot cancel directly once out for delivery without customer service escalation
}
