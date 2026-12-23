package microarch.delivery.core.command.assignorder;

import lombok.RequiredArgsConstructor;
import microarch.delivery.core.domain.model.aggregate.Courier;
import microarch.delivery.core.domain.model.aggregate.Order;
import microarch.delivery.core.domain.service.DispatchService;
import microarch.delivery.core.ports.CourierRepository;
import microarch.delivery.core.ports.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssignOrderCommandHandler {

    private final OrderRepository orderRepository;
    private final CourierRepository courierRepository;
    private final DispatchService dispatchService;

    @Transactional
    public void handle(AssignOrderCommand command) {
        Order order = orderRepository.findAnyCreated()
                .orElseThrow(() -> new IllegalStateException("Created order not found"));

        List<Courier> couriers = courierRepository.getAll();

        Courier courier = dispatchService.dispatch(order, couriers);

        courier.takeOrder(order);

        order.assign();

        courierRepository.update(courier);
        orderRepository.update(order);
    }
}