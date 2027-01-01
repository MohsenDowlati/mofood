package com.mofood.domain.model.order.state;

import com.mofood.domain.exception.InvalidStateTransitionException;
import com.mofood.domain.model.order.Order;

public interface OrderState {
    String getName();

    default void markPaymentPending(Order order) {
        throw new InvalidStateTransitionException(getName(), "MARK_PAYMENT_PENDING");
    }

    default void markPaid(Order order) {
        throw new InvalidStateTransitionException(getName(), "MARK_PAID");
    }

    default void acceptByRestaurant(Order order) {
        throw new InvalidStateTransitionException(getName(), "ACCEPT_BY_RESTAURANT");
    }

    default void startPreparation(Order order) {
        throw new InvalidStateTransitionException(getName(), "START_PREPARATION");
    }

    default void assignPartner(Order order, String partnerId) {
        throw new InvalidStateTransitionException(getName(), "ASSIGN_PARTNER");
    }

    default void pickupOrder(Order order) {
        throw new InvalidStateTransitionException(getName(), "PICKUP_ORDER");
    }

    default void completeDelivery(Order order) {
        throw new InvalidStateTransitionException(getName(), "COMPLETE_DELIVERY");
    }

    default void cancel(Order order, String reason) {
        throw new InvalidStateTransitionException(getName(), "CANCEL");
    }


}