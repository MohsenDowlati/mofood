package com.mofood.unit;

import com.mofood.domain.common.Location;
import com.mofood.domain.common.Money;
import com.mofood.domain.exception.InvalidStateTransitionException;
import com.mofood.domain.model.order.Order;
import com.mofood.domain.model.order.OrderId;
import com.mofood.domain.model.order.OrderItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderStateMachineTest {

    private Order order;

    @BeforeEach
    void setUp() {
        List<OrderItem> items = List.of(
                new OrderItem("ITEM-1", "Burger", Money.of(12.50), 2),
                new OrderItem("ITEM-2", "Fries", Money.of(4.00), 1)
        );
        order = new Order(
                OrderId.generate(),
                "CUSTOMER-100",
                "RESTAURANT-500",
                new Location("27, Times Square",40.7128, -74.0060),
                items
        );
    }

    @Test
    void testTotalCalculationIsCorrect() {
        // (12.50 * 2) + (4.00 * 1) = 29.00
        assertThat(order.calculateTotal()).isEqualTo(Money.of(29.00));
    }

    @Test
    void testHappyPathLifecycle() {
        assertThat(order.getState().getName()).isEqualTo("CREATED");

        order.markPaymentPending();
        assertThat(order.getState().getName()).isEqualTo("PAYMENT_PENDING");

        order.markPaid();
        assertThat(order.getState().getName()).isEqualTo("ACCEPTED");

        order.startPreparation();
        assertThat(order.getState().getName()).isEqualTo("PREPARING");

        order.assignPartner("RIDER-77");
        assertThat(order.getState().getName()).isEqualTo("ASSIGNED_TO_PARTNER");
        assertThat(order.getAssignedPartnerId()).isEqualTo("RIDER-77");

        order.pickup();
        assertThat(order.getState().getName()).isEqualTo("OUT_FOR_DELIVERY");

        order.deliver();
        assertThat(order.getState().getName()).isEqualTo("DELIVERED");
    }

    @Test
    void testIllegalTransitionThrowsException() {
        assertThatThrownBy(() -> order.deliver())
                .isInstanceOf(InvalidStateTransitionException.class)
                .hasMessageContaining("Action 'COMPLETE_DELIVERY' is not allowed while order is in 'CREATED' state.");
    }

    @Test
    void testCannotCancelWhenOutForDelivery() {
        order.markPaymentPending();
        order.markPaid();
        order.startPreparation();
        order.assignPartner("RIDER-77");
        order.pickup();

        assertThatThrownBy(() -> order.cancel("Changed my mind"))
                .isInstanceOf(InvalidStateTransitionException.class)
                .hasMessageContaining("Action 'CANCEL' is not allowed while order is in 'OUT_FOR_DELIVERY' state.");
    }
}
