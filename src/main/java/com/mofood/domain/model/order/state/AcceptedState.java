package com.mofood.domain.model.order.state;

import com.mofood.domain.model.order.Order;

public class AcceptedState implements OrderState {
    @Override
    public String getName() {
        return "ACCEPTED";
    }

    @Override
    public void startPreparation(Order order) {
        order.transitionTo(new PreparingState());
    }

    @Override
    public void cancel(Order order, String reason) {
        order.transitionTo(new CancelledState(reason));
    }
}
