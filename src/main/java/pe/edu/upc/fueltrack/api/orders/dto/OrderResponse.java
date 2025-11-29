package pe.edu.upc.fueltrack.api.orders.dto;

import pe.edu.upc.fueltrack.api.orders.domain.OrderStatus;

import java.time.LocalDateTime;

public record OrderResponse(
        Long id,
        String clientName,
        String providerName,
        String destination,
        String notes,
        Double quantity,
        String unit,
        OrderStatus status,
        LocalDateTime createdAt
) { }