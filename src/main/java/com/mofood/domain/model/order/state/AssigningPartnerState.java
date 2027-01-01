package com.mofood.domain.model.order.state;

import com.mofood.domain.model.order.Order;

public class AssigningPartnerState implements OrderState {
    @Override
    public String getName() {
        return "ASSIGNED_TO_PARTNER";
    }

    @Override
    public void pickupOrder(Order order) {
        order.transitionTo(new OutForDeliveryState());
    }

    @Override
    public void cancel(Order order, String reason) {
        order.transitionTo(new CancelledState(reason));
    }
}
