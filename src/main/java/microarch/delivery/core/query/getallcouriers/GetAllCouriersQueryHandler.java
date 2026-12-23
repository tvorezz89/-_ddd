package microarch.delivery.core.query.getallcouriers;

import lombok.RequiredArgsConstructor;
import microarch.delivery.core.domain.model.aggregate.Courier;
import microarch.delivery.core.ports.CourierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllCouriersQueryHandler {

    private final CourierRepository courierRepository;

    @Transactional(readOnly = true)
    public List<CourierDto> handle(GetAllCouriersQuery query) {
        return courierRepository.getAll().stream().map(this::toDto).toList();
    }

    private CourierDto toDto(Courier courier) {
        return new CourierDto(courier.getId(), courier.getName(), courier.getLocation().getX(),
                courier.getLocation().getY());
    }
}