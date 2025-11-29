package pe.edu.upc.fueltrack.api.fleet.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "trucks")
@Getter
@Setter
@NoArgsConstructor
public class Truck {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Ej: ABC-123
    @Column(nullable = false, unique = true)
    private String plate;

    // Capacidad en galones o litros (tú decides)
    private Double capacity;

    // Tipo de combustible / tipo de unidad (opcional)
    private String type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TruckStatus status = TruckStatus.AVAILABLE;

    // Activo/inactivo (por si en el futuro quieres "eliminar" sin borrar de BD)
    private boolean active = true;
}
