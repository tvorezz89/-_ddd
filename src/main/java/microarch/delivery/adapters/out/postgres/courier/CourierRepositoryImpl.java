package microarch.delivery.adapters.out.postgres.courier;

import lombok.RequiredArgsConstructor;
import microarch.delivery.core.domain.model.aggregate.Courier;
import microarch.delivery.core.ports.CourierRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class CourierRepositoryImpl implements CourierRepository {

    private final JpaCourierRepository jpaCourierRepository;
    private final CourierMapper courierMapper;

    @Override
    public void add(Courier courier) {
        jpaCourierRepository.save(courierMapper.toEntity(courier));
    }

    @Override
    public void update(Courier courier) {
        jpaCourierRepository.save(courierMapper.toEntity(courier));
    }

    @Override
    public Optional<Courier> getById(UUID id) {
        return jpaCourierRepository.findById(id).map(courierMapper::toDomain);
    }

    @Override
    public List<Courier> getAll() {
        return jpaCourierRepository.findAll().stream().map(courierMapper::toDomain).collect(Collectors.toList());
    }
}