package com.mofood.domain.model.order.state;

import com.mofood.domain.model.order.Order;

public class PaymentPendingState implements OrderState {
    @Override
    public String getName() {
        return "PAYMENT_PENDING";
    }

    @Override
    public void markPaid(Order order) {
        order.transitionTo(new AcceptedState());
    }

    @Override
    public void cancel(Order order, String reason) {
        order.transitionTo(new CancelledState(reason));
    }
}
