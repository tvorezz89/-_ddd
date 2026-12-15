package microarch.delivery.core.ports;

import microarch.delivery.core.domain.model.aggregate.Courier;

import java.util.List;
import java.util.Optional;

public interface CourierRepository {
    void add(Courier courier);

    void update(Courier courier);

    Optional<Courier> getById(String id);

    List<Courier> getAll();

}
