package microarch.delivery.core.command.completeorder;

import libs.errs.ConflictException;
import libs.errs.NotFoundCourierException;
import libs.errs.NotFoundOrderException;
import lombok.RequiredArgsConstructor;
import microarch.delivery.core.domain.model.aggregate.Courier;
import microarch.delivery.core.domain.model.aggregate.Order;
import microarch.delivery.core.ports.CourierRepository;
import microarch.delivery.core.ports.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CompleteOrderCommandHandler {

    private final CourierRepository courierRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public void handle(CompleteOrderCommand command) {
        Courier courier = courierRepository.getById(command.courierId())
                .orElseThrow(() -> new NotFoundCourierException(command.courierId()));

        Order order = orderRepository.findById(command.orderId())
                .orElseThrow(() -> new NotFoundOrderException(command.orderId()));
        try {
            courier.completeAssignment(order);
            order.complete();
        } catch (IllegalArgumentException e) {
            throw new ConflictException(e.getMessage());
        }

        courierRepository.update(courier);
        orderRepository.update(order);
    }
}