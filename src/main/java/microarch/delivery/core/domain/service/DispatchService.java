package microarch.delivery.core.domain.service;

import libs.errs.EmptyCouriersException;
import libs.errs.NoAvailableCourierException;
import libs.errs.WrongStatusException;
import microarch.delivery.core.domain.model.OrderStatus;
import microarch.delivery.core.domain.model.aggregate.Courier;
import microarch.delivery.core.domain.model.aggregate.Order;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class DispatchService {

    public Courier dispatch(Order order, List<Courier> couriers) {
        if (order == null) {
            throw new IllegalArgumentException("Order must not be null");
        }
        if (couriers == null) {
            throw new IllegalArgumentException("Couriers must not be null");
        }
        if (couriers.isEmpty()) {
            throw new EmptyCouriersException();
        }
        if (order.getStatus() != OrderStatus.CREATED) {
            throw new WrongStatusException(OrderStatus.CREATED.name());
        }
        return couriers.stream().filter(courier -> courier.canTake(order))
                .min(Comparator.comparingInt(courier -> courier.getLocation().calculateDistanceTo(order.getLocation())))
                .map(courier -> {
                    courier.takeOrder(order);
                    order.assign();
                    return courier;
                }).orElseThrow(NoAvailableCourierException::new);
    }
}
