package pe.edu.upc.fueltrack.api.fleet.dto;

import java.time.LocalDateTime;

public record FleetAssignmentResponse(
        Long assignmentId,
        Long orderId,
        Long truckId,
        String truckPlate,
        Double truckCapacity,
        String truckType,
        boolean delivered,
        LocalDateTime assignedAt,
        LocalDateTime deliveredAt
) { }
