package com.mofood.domain.model.order.state;

public class CancelledState implements OrderState {
    private final String reason;

    public CancelledState(String reason) {
        this.reason = reason;
    }

    @Override
    public String getName() {
        return "CANCELLED";
    }

    public String getReason() {
        return reason;
    }
}
