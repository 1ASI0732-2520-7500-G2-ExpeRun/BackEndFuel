package pe.edu.upc.fueltrack.api.fleet.web;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.fueltrack.api.fleet.domain.Truck;
import pe.edu.upc.fueltrack.api.fleet.dto.AssignTruckRequest;
import pe.edu.upc.fueltrack.api.fleet.dto.FleetAssignmentResponse;
import pe.edu.upc.fueltrack.api.fleet.service.FleetService;

import java.util.List;

@RestController
@RequestMapping("/api/fleet")
@RequiredArgsConstructor
public class FleetController {

    private final FleetService fleetService;

    // GET /api/fleet/trucks/available
    @GetMapping("/trucks/available")
    public List<Truck> listAvailableTrucks() {
        return fleetService.listAvailableTrucks();
    }

    // POST /api/fleet/assign
    @PostMapping("/assign")
    public FleetAssignmentResponse assignTruck(@RequestBody AssignTruckRequest request) {
        return fleetService.assignTruck(request);
    }

    // GET /api/fleet/assignments?orderId=123
    @GetMapping("/assignments")
    public List<FleetAssignmentResponse> listAssignmentsByOrder(@RequestParam Long orderId) {
        return fleetService.listAssignmentsByOrder(orderId);
    }

    // POST /api/fleet/delivered/{orderId}
    @PostMapping("/delivered/{orderId}")
    public FleetAssignmentResponse markDelivered(@PathVariable Long orderId) {
        return fleetService.markDelivered(orderId);
    }
}
