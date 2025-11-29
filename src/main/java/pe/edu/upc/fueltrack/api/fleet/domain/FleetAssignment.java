package pe.edu.upc.fueltrack.api.fleet.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "fleet_assignments")
@Getter
@Setter
@NoArgsConstructor
public class FleetAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ID del pedido (relación “lógica” con Orders)
    @Column(nullable = false)
    private Long orderId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "truck_id")
    private Truck truck;

    @Column(nullable = false)
    private LocalDateTime assignedAt;

    private LocalDateTime deliveredAt;

    // true si el pedido asociado ya fue entregado
    private boolean delivered;
}
