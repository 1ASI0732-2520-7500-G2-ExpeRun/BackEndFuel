package pe.edu.upc.fueltrack.api.orders.dto;


public record OrderRequest(
        String clientName,
        String providerName,
        String destination,
        String notes,
        Double quantity,
        String unit
) { }