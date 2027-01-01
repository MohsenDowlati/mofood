package com.mofood.concurrency;

import com.mofood.domain.common.Location;
import com.mofood.domain.model.delivery.DeliveryPartner;
import com.mofood.domain.strategy.NearestPartnerStrategy;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

class ConcurrentDriverMatchingTest {

    @Test
    void testSinglePartnerNeverDoubleAssigned() throws InterruptedException {
        NearestPartnerStrategy strategy = new NearestPartnerStrategy();
        Location restaurantLoc = new Location( "",40.7128, -74.0060 );

        DeliveryPartner singleDriver = new DeliveryPartner(
                "RIDER-007", "Mohsen", 4.9, new Location("",40.7130, -74.0055 )
        );
        List<DeliveryPartner> fleet = List.of(singleDriver);

        int competingOrders = 50;
        CountDownLatch startSignal = new CountDownLatch(1);
        CountDownLatch doneSignal = new CountDownLatch(competingOrders);

        AtomicInteger assignedCount = new AtomicInteger(0);
        List<Optional<DeliveryPartner>> results = new ArrayList<>();

        for (int i = 0; i < competingOrders; i++) {
            Thread.ofVirtual().start(() -> {
                try {
                    startSignal.await();
                    Optional<DeliveryPartner> matched = strategy.matchPartner(restaurantLoc, fleet);
                    if (matched.isPresent()) {
                        assignedCount.incrementAndGet();
                    }
                } catch (InterruptedException ignored) {
                } finally {
                    doneSignal.countDown();
                }
            });
        }

        startSignal.countDown();
        doneSignal.await();

        assertThat(assignedCount.get()).isEqualTo(1);
    }
}
