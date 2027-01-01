package com.mofood.domain.model.order;

import com.mofood.domain.common.Location;
import com.mofood.domain.common.Money;
import com.mofood.domain.model.order.state.CreatedState;
import com.mofood.domain.model.order.state.OrderState;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Order {
    private final OrderId id;
    private final String customerId;
    private final String restaurantId;
    private final Location deliveryLocation;
    private final List<OrderItem> items;
    private final Instant createdAt;

    private OrderState state;
    private String assignedPartnerId;

    public Order(OrderId id, String customerId, String restaurantId, Location deliveryLocation, List<OrderItem> items) {
        this.id = Objects.requireNonNull(id, "OrderId cannot be null");
        this.customerId = Objects.requireNonNull(customerId, "CustomerId cannot be null");
        this.restaurantId = Objects.requireNonNull(restaurantId, "RestaurantId cannot be null");
        this.deliveryLocation = Objects.requireNonNull(deliveryLocation, "DeliveryLocation cannot be null");

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("An order must have at least one item.");
        }
        this.items = new ArrayList<>(items);
        this.createdAt = Instant.now();
        this.state = new CreatedState();
    }

    public Money calculateTotal() {
        Money total = Money.ZERO;
        for (OrderItem item : items) {
            total = total.add(item.subtotal());
        }
        return total;
    }

    public void markPaymentPending() {
        state.markPaymentPending(this);
    }

    public void markPaid() {
        state.markPaid(this);
    }

    public void accept() {
        state.acceptByRestaurant(this);
    }

    public void startPreparation() {
        state.startPreparation(this);
    }

    public void assignPartner(String partnerId) {
        Objects.requireNonNull(partnerId, "PartnerId cannot be null");
        state.assignPartner(this, partnerId);
    }

    public void pickup() {
        state.pickupOrder(this);
    }

    public void deliver() {
        state.completeDelivery(this);
    }

    public void cancel(String reason) {
        state.cancel(this, reason);
    }

    public void transitionTo(OrderState newState) {
        this.state = Objects.requireNonNull(newState, "State cannot be null");
    }

    public OrderId getId() { return id; }
    public String getCustomerId() { return customerId; }
    public String getRestaurantId() { return restaurantId; }
    public Location getDeliveryLocation() { return deliveryLocation; }
    public List<OrderItem> getItems() { return Collections.unmodifiableList(items); }
    public OrderState getState() { return state; }
    public String getAssignedPartnerId() { return assignedPartnerId; }
    public void setAssignedPartnerId(String partnerId) { this.assignedPartnerId = partnerId; }
    public Instant getCreatedAt() { return createdAt; }
}
