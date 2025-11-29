package pe.edu.upc.fueltrack.api.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import pe.edu.upc.fueltrack.api.fleet.domain.Truck;
import pe.edu.upc.fueltrack.api.fleet.domain.TruckStatus;
import pe.edu.upc.fueltrack.api.fleet.repository.TruckRepository;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final TruckRepository truckRepository;

    @Override
    public void run(String... args) {
        // Solo crea datos si no hay camiones en la BD
        if (truckRepository.count() == 0) {
            Truck t1 = new Truck();
            t1.setPlate("ABC-123");
            t1.setCapacity(5000.0);
            t1.setType("Cisterna Diesel");
            t1.setStatus(TruckStatus.AVAILABLE);
            t1.setActive(true);

            Truck t2 = new Truck();
            t2.setPlate("XYZ-789");
            t2.setCapacity(8000.0);
            t2.setType("Cisterna Gasolina");
            t2.setStatus(TruckStatus.AVAILABLE);
            t2.setActive(true);

            truckRepository.saveAll(List.of(t1, t2));
        }
    }
}
