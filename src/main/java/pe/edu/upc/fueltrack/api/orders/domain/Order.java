package pe.edu.upc.fueltrack.api.orders.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Campos básicos que tu front usa (ajustamos luego si hace falta)
    private String clientName;
    private String providerName;
    private String destination;
    private String notes;

    private Double quantity;
    private String unit;          // galones, litros, etc.

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private LocalDateTime createdAt;
}
