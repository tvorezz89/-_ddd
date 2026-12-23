package microarch.delivery.core.command.createorder;

import lombok.RequiredArgsConstructor;
import microarch.delivery.core.domain.model.Location;
import microarch.delivery.core.domain.model.Volume;
import microarch.delivery.core.domain.model.aggregate.Order;
import microarch.delivery.core.ports.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateOrderCommandHandler {

    private final OrderRepository orderRepository;

    @Transactional
    public void handle(CreateOrderCommand command) {
        Location location = Location.create(1, 1);

        Volume volume = Volume.create(command.volume());

        Order order = Order.create(command.orderId(), location, volume);

        orderRepository.add(order);
    }
}
