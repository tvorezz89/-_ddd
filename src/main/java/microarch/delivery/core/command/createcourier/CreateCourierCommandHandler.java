package microarch.delivery.core.command.createcourier;

import lombok.RequiredArgsConstructor;
import microarch.delivery.core.domain.model.Location;
import microarch.delivery.core.domain.model.aggregate.Courier;
import microarch.delivery.core.ports.CourierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CreateCourierCommandHandler {

    private final CourierRepository courierRepository;

    @Transactional
    public UUID handle(CreateCourierCommand command) {
        Location location = Location.create(1, 1);

        Courier courier = Courier.create(location, command.name());

        courierRepository.add(courier);
        return courier.getId();
    }
}