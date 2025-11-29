package pe.edu.upc.fueltrack.api.fleet.dto;

public record AssignTruckRequest(
        Long orderId,
        Long truckId
) { }
