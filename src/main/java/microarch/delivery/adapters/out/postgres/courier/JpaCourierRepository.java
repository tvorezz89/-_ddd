package microarch.delivery.adapters.out.postgres.courier;

import microarch.delivery.adapters.out.postgres.model.CourierJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaCourierRepository extends JpaRepository<CourierJpaEntity, UUID> {
}