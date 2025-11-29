package pe.edu.upc.fueltrack.api.orders.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.upc.fueltrack.api.orders.domain.Order;
import pe.edu.upc.fueltrack.api.orders.domain.OrderStatus;
import pe.edu.upc.fueltrack.api.orders.dto.OrderRequest;
import pe.edu.upc.fueltrack.api.orders.dto.OrderResponse;
import pe.edu.upc.fueltrack.api.orders.repository.OrderRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public List<OrderResponse> listAll() {
        return orderRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public OrderResponse create(OrderRequest request) {
        Order order = new Order();
        order.setClientName(request.clientName());
        order.setProviderName(request.providerName());
        order.setDestination(request.destination());
        order.setNotes(request.notes());
        order.setQuantity(request.quantity());
        order.setUnit(request.unit());
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());

        Order saved = orderRepository.save(order);
        return toResponse(saved);
    }

    public OrderResponse getById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return toResponse(order);
    }

    public OrderResponse updateStatus(Long id, OrderStatus newStatus) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(newStatus);
        Order saved = orderRepository.save(order);
        return toResponse(saved);
    }

    private OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getClientName(),
                order.getProviderName(),
                order.getDestination(),
                order.getNotes(),
                order.getQuantity(),
                order.getUnit(),
                order.getStatus(),
                order.getCreatedAt()
        );
    }
}
