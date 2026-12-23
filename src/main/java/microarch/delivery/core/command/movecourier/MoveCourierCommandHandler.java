package microarch.delivery.core.command.movecourier;

import libs.errs.NotFoundCourierException;
import lombok.RequiredArgsConstructor;
import microarch.delivery.core.domain.model.Location;
import microarch.delivery.core.domain.model.aggregate.Courier;
import microarch.delivery.core.ports.CourierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MoveCourierCommandHandler {

    private final CourierRepository courierRepository;

    @Transactional
    public void handle(MoveCourierCommand command) {
        Courier courier = courierRepository.getById(command.courierId())
                .orElseThrow(() -> new NotFoundCourierException(command.courierId()));
        var domainLocation = Location.create(command.x(), command.y());
        courier.moveTo(domainLocation);

        courierRepository.update(courier);
    }
}