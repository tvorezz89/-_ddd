package microarch.delivery.adapters.out.postgres.order;

import microarch.delivery.adapters.out.postgres.model.OrderEntity;
import microarch.delivery.core.domain.model.Location;
import microarch.delivery.core.domain.model.Volume;
import microarch.delivery.core.domain.model.aggregate.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public OrderEntity toEntity(Order order) {
        return new OrderEntity(order.getId(), order.getLocation().getX(), order.getLocation().getY(),
                order.getVolume().getAmount(), order.getStatus());
    }

    public Order toDomain(OrderEntity entity) {
        return Order.restore(entity.getId(), Location.create(entity.getLocationX(), entity.getLocationY()),
                Volume.create(entity.getVolume()), entity.getStatus());
    }
}
