package com.mofood.domain.strategy;

import com.mofood.domain.common.Location;
import com.mofood.domain.model.delivery.DeliveryPartner;

import java.util.List;
import java.util.Optional;

public interface PartnerAssignmentStrategy {
    Optional<DeliveryPartner> matchPartner(Location restaurantLocation, List<DeliveryPartner> availablePartners);
}
