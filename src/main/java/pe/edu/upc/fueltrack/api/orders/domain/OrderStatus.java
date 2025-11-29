package pe.edu.upc.fueltrack.api.orders.domain;

public enum OrderStatus {
    PENDING,        // pedido creado por el cliente
    ASSIGNED,       // proveedor ya asignó camión
    IN_TRANSIT,     // en ruta
    DELIVERED,      // entregado
    CANCELLED       // cancelado
}
