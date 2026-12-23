package microarch.delivery.adapters.out.postgres.order;

import lombok.RequiredArgsConstructor;
import microarch.delivery.core.domain.model.OrderStatus;
import microarch.delivery.core.domain.model.aggregate.Order;
import microarch.delivery.core.ports.OrderRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class OrderRepositoryImpl implements OrderRepository {

    private final OrderJpaRepository jpaOrderRepository;
    private final OrderMapper orderMapper;

    @Override
    public void add(Order order) {
        jpaOrderRepository.save(orderMapper.toEntity(order));
    }

    @Override
    public void update(Order order) {
        jpaOrderRepository.save(orderMapper.toEntity(order));
    }

    @Override
    public Optional<Order> findById(UUID id) {
        return jpaOrderRepository.findById(id).map(orderMapper::toDomain);
    }

    @Override
    public Optional<Order> findAnyCreated() {
        return jpaOrderRepository.findFirstByStatus(OrderStatus.CREATED).map(orderMapper::toDomain);
    }

    @Override
    public List<Order> findAllAssigned() {
        return jpaOrderRepository.findAllByStatus(OrderStatus.ASSIGNED).stream().map(orderMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Order> findAllNotCompleted() {
        return jpaOrderRepository.findAllByStatusIn(List.of(OrderStatus.CREATED, OrderStatus.ASSIGNED)).stream()
                .map(orderMapper::toDomain).toList();
    }
}