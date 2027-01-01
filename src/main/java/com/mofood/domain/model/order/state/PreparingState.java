package com.mofood.domain.model.order.state;

import com.mofood.domain.model.order.Order;

public class PreparingState implements OrderState {
    @Override
    public String getName() {
        return "PREPARING";
    }

    @Override
    public void assignPartner(Order order, String partnerId) {
        order.setAssignedPartnerId(partnerId);
        order.transitionTo(new AssigningPartnerState());
    }

    @Override
    public void cancel(Order order, String reason) {
        order.transitionTo(new CancelledState(reason));
    }
}
