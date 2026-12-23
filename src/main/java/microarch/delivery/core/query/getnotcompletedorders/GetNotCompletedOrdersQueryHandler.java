package microarch.delivery.core.query.getnotcompletedorders;

import lombok.RequiredArgsConstructor;
import microarch.delivery.core.domain.model.aggregate.Order;
import microarch.delivery.core.ports.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetNotCompletedOrdersQueryHandler {

    private final OrderRepository orderRepository;

    @Transactional(readOnly = true)
    public List<OrderDto> handle(GetNotCompletedOrdersQuery query) {
        return orderRepository.findAllNotCompleted().stream().map(this::toDto).toList();
    }

    private OrderDto toDto(Order order) {
        return new OrderDto(order.getId(), order.getLocation().getX(), order.getLocation().getY());
    }
}