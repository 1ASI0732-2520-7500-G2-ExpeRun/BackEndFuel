package pe.edu.upc.fueltrack.api.orders.web;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.fueltrack.api.orders.domain.OrderStatus;
import pe.edu.upc.fueltrack.api.orders.dto.OrderRequest;
import pe.edu.upc.fueltrack.api.orders.dto.OrderResponse;
import pe.edu.upc.fueltrack.api.orders.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public List<OrderResponse> list() {
        return orderService.listAll();
    }

    @PostMapping
    public OrderResponse create(@RequestBody OrderRequest request) {
        return orderService.create(request);
    }

    @GetMapping("/{id}")
    public OrderResponse getById(@PathVariable Long id) {
        return orderService.getById(id);
    }

    @PatchMapping("/{id}/estado")
    public OrderResponse updateStatus(@PathVariable Long id,
                                      @RequestParam("status") OrderStatus status) {
        return orderService.updateStatus(id, status);
    }

    // TODO: GET /{id}/tracking (cuando definamos el modelo de tracking)
}
