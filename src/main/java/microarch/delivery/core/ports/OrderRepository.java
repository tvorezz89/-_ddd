package microarch.delivery.core.ports;

import microarch.delivery.core.domain.model.aggregate.Order;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {

    void add(Order order);

    void update(Order order);

    Optional<Order> findById(String id);

    Optional<Order> findAnyCreated();

    List<Order> findAllAssigned();

    List<Order> findAllNotCompleted();
}
