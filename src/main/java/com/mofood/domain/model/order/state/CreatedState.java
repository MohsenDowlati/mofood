package com.mofood.domain.model.order.state;

import com.mofood.domain.model.order.Order;

public class CreatedState implements OrderState {
    @Override
    public String getName() {
        return "CREATED";
    }

    @Override
    public void markPaymentPending(Order order) {
        order.transitionTo(new PaymentPendingState());
    }

    @Override
    public void cancel(Order order, String reason) {
        order.transitionTo(new CancelledState(reason));
    }
}
