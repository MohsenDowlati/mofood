package com.mofood.domain.strategy;

import com.mofood.domain.common.Location;
import com.mofood.domain.model.delivery.DeliveryPartner;
import com.mofood.domain.model.delivery.PartnerStatus;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class RatingWeightedNearestStrategy implements PartnerAssignmentStrategy {

    @Override
    public Optional<DeliveryPartner> matchPartner(Location restaurantLoc, List<DeliveryPartner> partners) {
        return partners.stream()
                .filter(p -> p.getStatus() == PartnerStatus.AVAILABLE)
                .sorted(Comparator.comparingDouble((DeliveryPartner p) -> {
                    double dist = p.getLiveLocation().distanceTo(restaurantLoc);
                    //score = rating / (1 + distance)
                    return -(p.getRating() / (1.0 + dist));
                }))
                .filter(DeliveryPartner::tryAssign)
                .findFirst();
    }
}

