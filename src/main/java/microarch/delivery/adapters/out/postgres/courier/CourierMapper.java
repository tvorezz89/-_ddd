package microarch.delivery.adapters.out.postgres.courier;


import microarch.delivery.adapters.out.postgres.model.AssignmentJpaEntity;
import microarch.delivery.adapters.out.postgres.model.CourierJpaEntity;
import microarch.delivery.core.domain.model.Assignment;
import microarch.delivery.core.domain.model.Location;
import microarch.delivery.core.domain.model.Volume;
import microarch.delivery.core.domain.model.aggregate.Courier;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CourierMapper {

    public CourierJpaEntity toEntity(Courier courier) {
        CourierJpaEntity entity = new CourierJpaEntity(courier.getId(), courier.getName(), courier.getLocation().getX(),
                courier.getLocation().getY(), courier.getMaxVolume().getAmount());

        courier.getAssignments().stream().map(this::toEntity).forEach(entity::addAssignment);

        return entity;
    }

    private AssignmentJpaEntity toEntity(Assignment assignment) {
        return new AssignmentJpaEntity(assignment.getId(), assignment.getOrderId(), assignment.getVolume().getAmount(),
                assignment.getLocation().getX(), assignment.getLocation().getY(), assignment.getStatus());
    }

    public Courier toDomain(CourierJpaEntity entity) {
        List<Assignment> assignments = entity.getAssignments().stream().map(this::toDomain)
                .collect(Collectors.toList());

        return Courier.restore(entity.getId(), entity.getName(),
                Location.create(entity.getLocationX(), entity.getLocationY()), assignments);
    }

    private Assignment toDomain(AssignmentJpaEntity entity) {
        return Assignment.restore(entity.getId(), entity.getOrderId(), Volume.create(entity.getVolume()),
                Location.create(entity.getLocationX(), entity.getLocationY()), entity.getStatus());
    }
}