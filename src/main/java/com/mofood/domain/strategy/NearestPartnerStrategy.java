package com.mofood.domain.strategy;

import com.mofood.domain.common.Location;
import com.mofood.domain.model.delivery.DeliveryPartner;
import com.mofood.domain.model.delivery.PartnerStatus;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class NearestPartnerStrategy implements PartnerAssignmentStrategy {

    @Override
    public Optional<DeliveryPartner> matchPartner(Location restaurantLocation, List<DeliveryPartner> partners) {
        // the nearest available partners
        List<DeliveryPartner> candidates = partners.stream()
                .filter(p -> p.getStatus() == PartnerStatus.AVAILABLE)
                .sorted(Comparator.comparingDouble(p -> p.getLiveLocation().distanceTo(restaurantLocation)))
                .toList();

        for (DeliveryPartner partner : candidates) {
            //thread-safe guard against race conditions
            if (partner.tryAssign()) {
                return Optional.of(partner);
            }
        }
        return Optional.empty();
    }
}
