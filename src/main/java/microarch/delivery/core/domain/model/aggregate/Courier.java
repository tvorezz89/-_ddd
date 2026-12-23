package microarch.delivery.core.domain.model.aggregate;

import jakarta.persistence.*;
import libs.ddd.Aggregate;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import microarch.delivery.core.domain.model.Assignment;
import microarch.delivery.core.domain.model.Location;
import microarch.delivery.core.domain.model.OrderStatus;
import microarch.delivery.core.domain.model.Status;
import microarch.delivery.core.domain.model.Volume;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@NoArgsConstructor(force = true, access = AccessLevel.PROTECTED)
@Getter
public class Courier extends Aggregate<UUID> {
    private static final double VOLUME_MAX = 20.0;

    private final String name;
    private final Volume maxVolume;
    private Location location;
    private List<Assignment> assignments = new ArrayList<>();

    private Courier(UUID id, String name, Location location) {
        super(id);
        this.name = name;
        this.maxVolume = Volume.create(VOLUME_MAX);
        this.location = location;
    }

    private Courier(UUID id, String name, Location location, List<Assignment> assignments) {
        super(id);
        this.name = name;
        this.assignments = assignments;
        this.maxVolume = Volume.create(VOLUME_MAX);
        this.location = location;
    }

    public static Courier create(Location location, String name) {
        if (location == null)
            throw new IllegalArgumentException("Courier location must not be null");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Courier name must not be blank");
        return new Courier(UUID.randomUUID(), name, location);
    }

    public boolean canTake(Order order) {
        if (order == null)
            throw new IllegalArgumentException("Order must not be null");
        if (order.getStatus() != OrderStatus.CREATED)
            return false;
        Volume current = calcCurrentVolume();
        var sumValue = current.add(order.getVolume());
        return sumValue.isLessOrEqual(maxVolume);
    }

    public Volume calcCurrentVolume() {
        Volume volume = Volume.create(0);
        return assignments.stream().filter(a -> Status.ASSIGNED == a.getStatus()).map(Assignment::getVolume)
                .reduce(volume, Volume::add);
    }

    public void takeOrder(Order order) {
        if (!canTake(order)) {
            throw new IllegalArgumentException("Courier can t take this order!");
        }
        var assignment = Assignment.create(order.getId(), order.getVolume(), order.getLocation(), Status.ASSIGNED);
        if (assignments.stream().map(Assignment::getOrderId).anyMatch(s -> s.equals(order.getId()))) {
            throw new IllegalArgumentException("Assignment with this order already has added!");
        }
        assignments.add(assignment);
    }

    public void completeAssignment(Order order) {
        if (order == null)
            throw new IllegalArgumentException("Order must not be null");
        Assignment assignment = findAssignment(order);
        if (assignment == null)
            throw new IllegalArgumentException("Assignment not found for order: " + order.getId());
        assignment.complete(location);
    }

    public void moveTo(Location destination) {
        if (destination == null)
            throw new IllegalArgumentException("Destination must not be null");
        if (location.calculateDistanceTo(destination) > 1) {
            throw new IllegalArgumentException("Courier can move at most one cell");
        }
        this.location = destination;
    }

    private Assignment findAssignment(Order order) {
        return assignments.stream().filter(a -> a.getOrderId().equals(order.getId())).findFirst().orElse(null);
    }

    public static Courier restore(UUID id, String name, Location location, List<Assignment> assignments) {
        return new Courier(id, name, location, assignments);
    }
}
