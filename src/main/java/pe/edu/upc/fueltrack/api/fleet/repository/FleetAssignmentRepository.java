package pe.edu.upc.fueltrack.api.fleet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upc.fueltrack.api.fleet.domain.FleetAssignment;

import java.util.List;
import java.util.Optional;

public interface FleetAssignmentRepository extends JpaRepository<FleetAssignment, Long> {

    List<FleetAssignment> findByOrderId(Long orderId);

    Optional<FleetAssignment> findTopByOrderIdOrderByAssignedAtDesc(Long orderId);
}
