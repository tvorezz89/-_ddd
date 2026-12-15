package microarch.delivery.adapters.out.postgres.order;

import microarch.delivery.adapters.out.postgres.model.OrderEntity;
import microarch.delivery.core.domain.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface OrderJpaRepository extends JpaRepository<OrderEntity, String> {
    Optional<OrderEntity> findFirstByStatus(OrderStatus status);

    List<OrderEntity> findAllByStatus(OrderStatus status);

    List<OrderEntity> findAllByStatusIn(Collection<OrderStatus> statuses);
}
