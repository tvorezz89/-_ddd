package microarch.delivery.core.application;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import microarch.delivery.core.domain.model.aggregate.Courier;
import microarch.delivery.core.domain.model.aggregate.Order;
import microarch.delivery.core.ports.CourierRepository;
import microarch.delivery.core.ports.OrderRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AssignOrderUseCase {

    private final OrderRepository orderRepository;
    private final CourierRepository courierRepository;

    @Transactional
    public void execute(Order order, Courier courier) {
        orderRepository.update(order);
        courierRepository.update(courier);
    }
}
