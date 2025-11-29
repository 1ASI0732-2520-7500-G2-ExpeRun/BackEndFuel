package pe.edu.upc.fueltrack.api.orders.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upc.fueltrack.api.orders.domain.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
