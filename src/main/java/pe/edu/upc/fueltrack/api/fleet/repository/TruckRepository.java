package pe.edu.upc.fueltrack.api.fleet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upc.fueltrack.api.fleet.domain.Truck;
import pe.edu.upc.fueltrack.api.fleet.domain.TruckStatus;

import java.util.List;

public interface TruckRepository extends JpaRepository<Truck, Long> {

    List<Truck> findByStatusAndActiveTrue(TruckStatus status);
}
