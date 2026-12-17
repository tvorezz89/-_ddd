package microarch.delivery.adapters.out.postgres.courier;

import microarch.delivery.adapters.out.postgres.model.CourierJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaCourierRepository extends JpaRepository<CourierJpaEntity, String> {
}