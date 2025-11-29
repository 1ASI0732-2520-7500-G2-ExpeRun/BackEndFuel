package pe.edu.upc.fueltrack.api.fleet.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upc.fueltrack.api.fleet.domain.FleetAssignment;
import pe.edu.upc.fueltrack.api.fleet.domain.Truck;
import pe.edu.upc.fueltrack.api.fleet.domain.TruckStatus;
import pe.edu.upc.fueltrack.api.fleet.dto.AssignTruckRequest;
import pe.edu.upc.fueltrack.api.fleet.dto.FleetAssignmentResponse;
import pe.edu.upc.fueltrack.api.fleet.repository.FleetAssignmentRepository;
import pe.edu.upc.fueltrack.api.fleet.repository.TruckRepository;
import pe.edu.upc.fueltrack.api.orders.domain.OrderStatus;
import pe.edu.upc.fueltrack.api.orders.repository.OrderRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FleetService {

    private final TruckRepository truckRepository;
    private final FleetAssignmentRepository fleetAssignmentRepository;
    private final OrderRepository orderRepository;

    // 1) Listar camiones disponibles
    public List<Truck> listAvailableTrucks() {
        return truckRepository.findByStatusAndActiveTrue(TruckStatus.AVAILABLE);
    }

    // 2) Asignar camión a pedido
    @Transactional
    public FleetAssignmentResponse assignTruck(AssignTruckRequest request) {
        Truck truck = truckRepository.findById(request.truckId())
                .orElseThrow(() -> new RuntimeException("Truck not found"));

        if (truck.getStatus() != TruckStatus.AVAILABLE) {
            throw new RuntimeException("Truck is not available");
        }

        // Cambiamos el estado del camión
        truck.setStatus(TruckStatus.ASSIGNED);
        truckRepository.save(truck);

        // Creamos el registro de asignación
        FleetAssignment assignment = new FleetAssignment();
        assignment.setOrderId(request.orderId());
        assignment.setTruck(truck);
        assignment.setAssignedAt(LocalDateTime.now());
        assignment.setDelivered(false);

        FleetAssignment saved = fleetAssignmentRepository.save(assignment);

        // ACTUALIZAR PEDIDO -> ASSIGNED
        orderRepository.findById(request.orderId())
                .ifPresent(order -> {
                    order.setStatus(OrderStatus.ASSIGNED);
                    orderRepository.save(order);
                });

        return toResponse(saved);
    }

    // 3) Listar asignaciones por pedido
    public List<FleetAssignmentResponse> listAssignmentsByOrder(Long orderId) {
        return fleetAssignmentRepository.findByOrderId(orderId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // 4) Marcar pedido como entregado
    @Transactional
    public FleetAssignmentResponse markDelivered(Long orderId) {
        FleetAssignment assignment = fleetAssignmentRepository
                .findTopByOrderIdOrderByAssignedAtDesc(orderId)
                .orElseThrow(() -> new RuntimeException("Assignment not found for order " + orderId));

        if (!assignment.isDelivered()) {
            assignment.setDelivered(true);
            assignment.setDeliveredAt(LocalDateTime.now());

            // Liberamos el camión
            Truck truck = assignment.getTruck();
            truck.setStatus(TruckStatus.AVAILABLE);
            truckRepository.save(truck);

            fleetAssignmentRepository.save(assignment);

            // ACTUALIZAR PEDIDO -> DELIVERED
            orderRepository.findById(orderId)
                    .ifPresent(order -> {
                        order.setStatus(OrderStatus.DELIVERED);
                        orderRepository.save(order);
                    });
        }

        return toResponse(assignment);
    }

    // Mapper
    private FleetAssignmentResponse toResponse(FleetAssignment assignment) {
        Truck truck = assignment.getTruck();
        return new FleetAssignmentResponse(
                assignment.getId(),
                assignment.getOrderId(),
                truck.getId(),
                truck.getPlate(),
                truck.getCapacity(),
                truck.getType(),
                assignment.isDelivered(),
                assignment.getAssignedAt(),
                assignment.getDeliveredAt()
        );
    }
}
