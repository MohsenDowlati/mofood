package com.mofood.concurrency;

import com.mofood.domain.common.Money;
import com.mofood.domain.exception.InsufficientStockException;
import com.mofood.domain.model.order.OrderItem;
import com.mofood.domain.model.restaurant.ConcurrentInventoryManager;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

class ConcurrentInventoryTest {

    @Test
    void testConcurrentReservationsNeverOversell() throws InterruptedException {
        ConcurrentInventoryManager inventory = new ConcurrentInventoryManager();
        String itemId = "SPECIAL-PIZZA";
        int totalStock = 10;
        inventory.registerItem(itemId, "Special Truffle Pizza", totalStock);

        int concurrentShoppers = 100;
        CountDownLatch startGun = new CountDownLatch(1);
        CountDownLatch finishGate = new CountDownLatch(concurrentShoppers);

        AtomicInteger successfulOrders = new AtomicInteger(0);
        AtomicInteger failedOrders = new AtomicInteger(0);

        for (int i = 0; i < concurrentShoppers; i++) {
            Thread.ofVirtual().start(() -> {
                try {
                    startGun.await();
                    inventory.reserveAllOrNone(List.of(
                            new OrderItem(itemId, "Special Truffle Pizza", Money.of(20.0), 1)
                    ));
                    successfulOrders.incrementAndGet();
                } catch (InsufficientStockException ex) {
                    failedOrders.incrementAndGet();
                } catch (InterruptedException ignored) {
                } finally {
                    finishGate.countDown();
                }
            });
        }

        startGun.countDown();
        finishGate.await();
        
        assertThat(successfulOrders.get()).isEqualTo(10);
        assertThat(failedOrders.get()).isEqualTo(90);
        assertThat(inventory.getStock(itemId)).isEqualTo(0);
    }
}
