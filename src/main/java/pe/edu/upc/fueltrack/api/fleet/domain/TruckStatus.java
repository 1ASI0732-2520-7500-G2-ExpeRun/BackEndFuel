package pe.edu.upc.fueltrack.api.fleet.domain;

public enum TruckStatus {
    AVAILABLE,      // Disponible para asignar
    ASSIGNED,       // Asignado a un pedido
    IN_MAINTENANCE, // En mantenimiento
    OUT_OF_SERVICE  // Fuera de servicio
}
